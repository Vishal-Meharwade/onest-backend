CREATE TABLE skills (
id BIGSERIAL PRIMARY KEY,
name TEXT UNIQUE NOT NULL,
category TEXT
);


CREATE TABLE syllabus_skills (
id BIGSERIAL PRIMARY KEY,
college_id BIGINT NOT NULL,
skill_id BIGINT NOT NULL
);


CREATE TABLE skill_passports (
id BIGSERIAL PRIMARY KEY,
user_id BIGINT NOT NULL,
issued_at TIMESTAMP DEFAULT now(),
verified BOOLEAN DEFAULT false
);


CREATE TABLE skill_passport_details (
id BIGSERIAL PRIMARY KEY,
passport_id BIGINT REFERENCES skill_passports(id),
skill_id BIGINT,
confidence DOUBLE PRECISION
);