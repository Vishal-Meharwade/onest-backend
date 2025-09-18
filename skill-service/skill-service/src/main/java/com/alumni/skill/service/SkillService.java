package com.alumni.skill.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.alumni.skill.entity.AlumniProfile;
import com.alumni.skill.entity.Skill;
import com.alumni.skill.repository.AlumniProfileRepository;
import com.alumni.skill.repository.SkillRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SkillService {
    private final SkillRepository skillRepository;
    private final AlumniProfileRepository profileRepository;

    public Skill addSkill(String usn, Skill skill) {
        AlumniProfile profile = profileRepository.findByUsn(usn)
                .orElseThrow(() -> new RuntimeException("Alumni not found"));
        skill.setAlumniProfile(profile);
        return skillRepository.save(skill);
    }

    public List<Skill> getSkills(Long alumniId) {
        return skillRepository.findByAlumniProfileId(alumniId);
    }

    public void verifySkill(Long skillId) {
        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() -> new RuntimeException("Skill not found"));
        skill.setVerified(true);
        skillRepository.save(skill);
    }

    public void endorseSkill(Long skillId, String endorserName) {
        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() -> new RuntimeException("Skill not found"));
        skill.getEndorsements().add(endorserName);
        skillRepository.save(skill);
    }
}