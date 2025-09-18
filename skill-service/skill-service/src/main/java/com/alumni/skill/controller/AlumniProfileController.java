package com.alumni.skill.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.alumni.skill.entity.AlumniProfile;
import com.alumni.skill.service.AlumniProfileService;

import java.util.List;

@RestController
@RequestMapping("/api/profiles")
@RequiredArgsConstructor
public class AlumniProfileController {
    private final AlumniProfileService profileService;

    @PostMapping
    public ResponseEntity<AlumniProfile> createOrUpdate(@RequestBody AlumniProfile profile) {
        return ResponseEntity.ok(profileService.createOrUpdateProfile(profile));
    }

    @GetMapping
    public ResponseEntity<List<AlumniProfile>> getAllProfiles() {
        return ResponseEntity.ok(profileService.getAllProfiles());
    }

    @GetMapping("/{usn}")
    public ResponseEntity<AlumniProfile> getProfile(@PathVariable String usn) {
        return ResponseEntity.ok(profileService.getProfileByUsn(usn));
    }

    @PutMapping("/{usn}/verify-certificate")
    public ResponseEntity<String> verifyCertificate(@PathVariable String usn) {
        profileService.verifyCertificate(usn);
        return ResponseEntity.ok("Degree certificate verified for USN: " + usn);
    }
}