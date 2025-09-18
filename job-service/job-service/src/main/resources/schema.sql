CREATE TABLE employers (
id BIGSERIAL PRIMARY KEY,
user_id BIGINT, -- link to auth service user id (logical)
company_name TEXT,
website TEXT,
verified BOOLEAN DEFAULT false
);


CREATE TABLE jobs (
id BIGSERIAL PRIMARY KEY,
employer_id BIGINT REFERENCES employers(id),
title TEXT,
description TEXT,
location TEXT,
posted_at TIMESTAMP DEFAULT now(),
status TEXT DEFAULT 'OPEN'
);


CREATE TABLE job_required_skills (
id BIGSERIAL PRIMARY KEY,
job_id BIGINT REFERENCES jobs(id),
skill_id BIGINT NOT NULL
);


CREATE TABLE applications (
id BIGSERIAL PRIMARY KEY,
job_id BIGINT REFERENCES jobs(id),
alumni_user_id BIGINT NOT NULL,
applied_at TIMESTAMP DEFAULT now(),
status TEXT DEFAULT 'APPLIED'
);


CREATE TABLE referrals (
id BIGSERIAL PRIMARY KEY,
referrer_user_id BIGINT NOT NULL,
referred_user_id BIGINT NOT NULL,
job_id BIGINT,
referred_at TIMESTAMP DEFAULT now(),
points INT DEFAULT 0
);