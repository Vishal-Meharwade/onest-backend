package com.alumni.job.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.alumni.job.entity.Referral;
import com.alumni.job.service.ReferralService;

import java.util.List;

@RestController
@RequestMapping("/api/referrals")
@RequiredArgsConstructor
public class ReferralController {
	
    private final ReferralService referralService;

    @PostMapping
    public ResponseEntity<Referral> refer(@RequestBody Referral referral) {
        return ResponseEntity.ok(referralService.refer(referral));
    }

    @GetMapping
    public ResponseEntity<List<Referral>> getAll() {
        return ResponseEntity.ok(referralService.getReferrals());
    }
}