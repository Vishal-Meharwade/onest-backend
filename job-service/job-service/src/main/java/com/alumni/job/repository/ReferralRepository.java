package com.alumni.job.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alumni.job.entity.Referral;

public interface ReferralRepository extends JpaRepository<Referral, Long> { }

