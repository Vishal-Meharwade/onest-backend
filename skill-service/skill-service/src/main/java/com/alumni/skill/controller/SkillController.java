package com.alumni.skill.controller;



import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.alumni.skill.entity.Skill;

import java.util.List;

@RestController
@RequestMapping("/api/skills")
@RequiredArgsConstructor
public class SkillController {
    private final com.alumni.skill.service.SkillService skillService;

    @PostMapping("/{usn}")
    public ResponseEntity<Skill> addSkill(@PathVariable String usn, @RequestBody Skill skill) {
        return ResponseEntity.ok(skillService.addSkill(usn, skill));
    }

    @GetMapping("/{alumniId}")
    public ResponseEntity<List<Skill>> getSkills(@PathVariable Long alumniId) {
        return ResponseEntity.ok(skillService.getSkills(alumniId));
    }

    @PutMapping("/{skillId}/verify")
    public ResponseEntity<String> verifySkill(@PathVariable Long skillId) {
        skillService.verifySkill(skillId);
        return ResponseEntity.ok("Skill verified successfully");
    }

    @PutMapping("/{skillId}/endorse")
    public ResponseEntity<String> endorseSkill(@PathVariable Long skillId, @RequestParam String endorser) {
        skillService.endorseSkill(skillId, endorser);
        return ResponseEntity.ok("Skill endorsed by " + endorser);
    }
}
