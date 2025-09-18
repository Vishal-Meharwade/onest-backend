CREATE TABLE colleges (
id BIGSERIAL PRIMARY KEY,
code TEXT UNIQUE NOT NULL,
name TEXT NOT NULL,
city TEXT,
state TEXT,
created_at TIMESTAMP DEFAULT now()
);


CREATE TABLE users (
id BIGSERIAL PRIMARY KEY,
email TEXT UNIQUE NOT NULL,
phone TEXT,
password_hash TEXT,
full_name TEXT,
role TEXT NOT NULL,
college_id BIGINT REFERENCES colleges(id),
status TEXT DEFAULT 'PENDING', -- PENDING, ACTIVE
created_at TIMESTAMP DEFAULT now()
);


CREATE TABLE alumni_profiles (
id BIGSERIAL PRIMARY KEY,
user_id BIGINT REFERENCES users(id) UNIQUE,
graduation_year INT,
degree TEXT,
branch TEXT,
resume_url TEXT,
linkedin_url TEXT,
skill_passport_id BIGINT,
verified BOOLEAN DEFAULT false
);