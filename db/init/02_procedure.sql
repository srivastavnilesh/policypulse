-- PL/SQL layer: functions, procedure, audit trigger, triage view

create or replace function fn_age_band(p_age int) returns text
language sql immutable as $$
    select case
        when p_age <= 30 then '18-30'
        when p_age <= 45 then '31-45'
        else '46-60'
    end;
$$;

create or replace function fn_calculate_premium(
    p_plan text, p_age int, p_sum_assured numeric, p_term_years int
) returns numeric
language plpgsql stable as $$
declare
    v_rate numeric;
    v_term_factor numeric;
begin
    select rate_per_1000 into v_rate
      from plan_rates
     where plan_type = p_plan and age_band = fn_age_band(p_age);
    if v_rate is null then
        raise exception 'No rate card for plan % at age %', p_plan, p_age;
    end if;
    v_term_factor := 1 + (p_term_years - 10) * 0.005;
    if v_term_factor < 0.9 then v_term_factor := 0.9; end if;
    return round((p_sum_assured / 1000.0) * v_rate * v_term_factor, 2);
end;
$$;

create or replace procedure sp_settle_claim(
    p_claim_id bigint, p_decision text, p_payout numeric
)
language plpgsql as $$
declare
    v_status text;
begin
    select status into v_status from claims where id = p_claim_id for update;
    if not found then
        raise exception 'Claim % does not exist', p_claim_id;
    end if;
    if v_status in ('SETTLED','REJECTED') then
        raise exception 'Claim % already closed with status %', p_claim_id, v_status;
    end if;
    if p_decision = 'SETTLE' then
        update claims set status = 'SETTLED', decided_at = now(), payout_amount = p_payout
         where id = p_claim_id;
        insert into claim_settlements (claim_id, settled_amount, reference_no)
        values (p_claim_id, p_payout, 'STL-' || lpad(p_claim_id::text, 6, '0'));
    elsif p_decision = 'REJECT' then
        update claims set status = 'REJECTED', decided_at = now(), payout_amount = 0
         where id = p_claim_id;
    else
        raise exception 'Decision must be SETTLE or REJECT, got %', p_decision;
    end if;
end;
$$;

create or replace function trg_fn_policy_audit() returns trigger
language plpgsql as $$
begin
    if old.annual_premium is distinct from new.annual_premium then
        insert into policy_audit (policy_id, changed_field, old_value, new_value)
        values (new.id, 'annual_premium', old.annual_premium::text, new.annual_premium::text);
    end if;
    if old.status is distinct from new.status then
        insert into policy_audit (policy_id, changed_field, old_value, new_value)
        values (new.id, 'status', old.status, new.status);
    end if;
    return new;
end;
$$;

drop trigger if exists trg_policy_audit on policies;
create trigger trg_policy_audit
    after update on policies
    for each row execute function trg_fn_policy_audit();

create or replace view vw_claims_triage as
select c.id as claim_id, p.policy_number, p.holder_name, c.claim_type, c.severity, c.status,
       round(extract(epoch from (now() - c.registered_at)) / 3600.0, 1) as age_hours,
       (c.severity >= 4 and extract(epoch from (now() - c.registered_at)) / 3600.0 > 24) as sla_at_risk
  from claims c
  join policies p on p.id = c.policy_id
 where c.status in ('REGISTERED','UNDER_REVIEW');