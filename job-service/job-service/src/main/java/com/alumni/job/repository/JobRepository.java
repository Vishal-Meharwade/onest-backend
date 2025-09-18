package com.alumni.job.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.alumni.job.entity.Job;

public interface JobRepository extends JpaRepository<Job, Long> { }
