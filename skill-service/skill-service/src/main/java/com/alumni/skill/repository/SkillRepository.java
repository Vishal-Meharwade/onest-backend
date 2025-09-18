package com.alumni.skill.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alumni.skill.entity.Skill;

import java.util.List;

public interface SkillRepository extends JpaRepository<Skill, Long> {
    List<Skill> findByAlumniProfileId(Long alumniId);
}