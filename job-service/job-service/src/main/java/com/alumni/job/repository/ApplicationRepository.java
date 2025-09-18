package com.alumni.job.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.alumni.job.entity.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long> { }
