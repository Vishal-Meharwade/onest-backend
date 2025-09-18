package com.alumni.skill.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alumni.skill.entity.AlumniProfile;

import java.util.Optional;

public interface AlumniProfileRepository extends JpaRepository<AlumniProfile, Long> {
    Optional<AlumniProfile> findByUsn(String usn);
}