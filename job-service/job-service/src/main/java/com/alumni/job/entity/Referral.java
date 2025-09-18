package com.alumni.job.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "referrals")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Referral {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long referrerId;       // alumni who referred
    private Long referredAlumniId; // alumni being referred
    private Long jobId;
    private LocalDateTime referralDate = LocalDateTime.now();
}
