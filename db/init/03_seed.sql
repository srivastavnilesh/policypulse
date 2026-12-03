insert into plan_rates (plan_type, age_band, rate_per_1000) values
 ('TERM','18-30',2.10), ('TERM','31-45',3.40), ('TERM','46-60',6.80),
 ('ENDOWMENT','18-30',4.50), ('ENDOWMENT','31-45',6.20), ('ENDOWMENT','46-60',9.90),
 ('ULIP','18-30',3.20), ('ULIP','31-45',4.80), ('ULIP','46-60',7.50)
on conflict do nothing;

insert into policies (policy_number, holder_name, age_at_issue, plan_type, sum_assured, term_years, annual_premium, status, issued_on) values
 ('PP-2021-0001','Aarav Sharma',29,'TERM',      1000000,20, fn_calculate_premium('TERM',29,1000000,20),     'ACTIVE','2021-04-12'),
 ('PP-2021-0002','Diya Patel',  38,'ENDOWMENT',  750000,15, fn_calculate_premium('ENDOWMENT',38,750000,15), 'ACTIVE','2021-07-01'),
 ('PP-2022-0003','Rohan Iyer',  45,'ULIP',      1200000,10, fn_calculate_premium('ULIP',45,1200000,10),     'ACTIVE','2022-01-20'),
 ('PP-2022-0004','Meera Nair',  52,'TERM',       500000,12, fn_calculate_premium('TERM',52,500000,12),      'LAPSED','2022-03-15'),
 ('PP-2023-0005','Kabir Mehta', 26,'TERM',      2000000,30, fn_calculate_premium('TERM',26,2000000,30),     'ACTIVE','2023-06-05'),
 ('PP-2023-0006','Ananya Rao',  33,'ENDOWMENT',  900000,20, fn_calculate_premium('ENDOWMENT',33,900000,20), 'ACTIVE','2023-11-11')
on conflict do nothing;

insert into claims (policy_id, claim_type, severity, status, registered_at) values
 (1,'CRITICAL_ILLNESS',4,'REGISTERED',   now() - interval '30 hours'),
 (2,'DEATH',           5,'UNDER_REVIEW', now() - interval '12 hours'),
 (5,'MATURITY',        2,'REGISTERED',   now() - interval '6 hours'),
 (3,'CRITICAL_ILLNESS',3,'UNDER_REVIEW', now() - interval '50 hours');