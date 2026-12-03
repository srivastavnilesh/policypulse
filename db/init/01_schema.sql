-- PolicyPulse core schema: life-insurance domain
create table if not exists plan_rates (
    plan_type     text not null check (plan_type in ('TERM','ENDOWMENT','ULIP')),
    age_band      text not null check (age_band in ('18-30','31-45','46-60')),
    rate_per_1000 numeric(10,2) not null,
    primary key (plan_type, age_band)
);

create table if not exists policies (
    id             bigserial primary key,
    policy_number  text not null unique,
    holder_name    text not null,
    age_at_issue   int  not null check (age_at_issue between 18 and 65),
    plan_type      text not null check (plan_type in ('TERM','ENDOWMENT','ULIP')),
    sum_assured    numeric(14,2) not null check (sum_assured > 0),
    term_years     int not null check (term_years between 5 and 35),
    annual_premium numeric(12,2),
    status         text not null default 'ACTIVE' check (status in ('ACTIVE','LAPSED','MATURED')),
    issued_on      date not null default current_date,
    created_at     timestamptz not null default now()
);

create table if not exists claims (
    id            bigserial primary key,
    policy_id     bigint not null references policies(id),
    claim_type    text not null check (claim_type in ('DEATH','MATURITY','CRITICAL_ILLNESS')),
    severity      int not null check (severity between 1 and 5),
    status        text not null default 'REGISTERED'
                  check (status in ('REGISTERED','UNDER_REVIEW','APPROVED','SETTLED','REJECTED')),
    registered_at timestamptz not null default now(),
    decided_at    timestamptz,
    payout_amount numeric(14,2)
);

create table if not exists claim_settlements (
    id             bigserial primary key,
    claim_id       bigint not null unique references claims(id),
    settled_amount numeric(14,2) not null,
    reference_no   text not null,
    settled_at     timestamptz not null default now()
);

create table if not exists policy_audit (
    id          bigserial primary key,
    policy_id   bigint not null,
    changed_field text not null,
    old_value   text,
    new_value   text,
    changed_at  timestamptz not null default now()
);