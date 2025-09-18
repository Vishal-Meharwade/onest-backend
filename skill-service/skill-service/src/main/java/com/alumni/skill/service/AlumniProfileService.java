package com.alumni.skill.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.alumni.skill.entity.AlumniProfile;
import com.alumni.skill.repository.AlumniProfileRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlumniProfileService {
    private final AlumniProfileRepository profileRepository;

    public AlumniProfile createOrUpdateProfile(AlumniProfile profile) {
        return profileRepository.save(profile);
    }

    public List<AlumniProfile> getAllProfiles() {
        return profileRepository.findAll();
    }

    public AlumniProfile getProfileByUsn(String usn) {
        return profileRepository.findByUsn(usn)
                .orElseThrow(() -> new RuntimeException("Profile not found with USN: " + usn));
    }

    public void verifyCertificate(String usn) {
        AlumniProfile profile = getProfileByUsn(usn);
        profile.setCertificateVerified(true);
        profileRepository.save(profile);
    }
}