package com.alumni.job.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.alumni.job.entity.Referral;
import com.alumni.job.repository.ReferralRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReferralService {
    private final ReferralRepository referralRepository;

    public Referral refer(Referral referral) {
        return referralRepository.save(referral);
    }

    public List<Referral> getReferrals() {
        return referralRepository.findAll();
    }
}