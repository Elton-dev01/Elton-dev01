create table incidents (
 id bigint generated always as identity primary key,
 title varchar(120) not null check (length(trim(title))>0),
 site varchar(80) not null check (length(trim(site))>0),
 severity varchar(10) not null check (severity in ('LOW','MEDIUM','HIGH','CRITICAL')),
 status varchar(20) not null check (status in ('OPEN','INVESTIGATING','RESOLVED')),
 created_by varchar(100) not null,
 created_at timestamptz not null default now(),
 version bigint not null default 0 check (version>=0)
);
create table incident_events (
 id bigint generated always as identity primary key,
 incident_id bigint not null references incidents(id),
 from_status varchar(20) check (from_status in ('OPEN','INVESTIGATING','RESOLVED')),
 to_status varchar(20) not null check (to_status in ('OPEN','INVESTIGATING','RESOLVED')),
 actor varchar(100) not null,
 note varchar(500) not null,
 occurred_at timestamptz not null default now()
);
create index incident_events_incident_id on incident_events(incident_id,id);
