package com.alumni.job.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "applications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long jobId;
    private Long alumniId;
    private LocalDateTime appliedAt = LocalDateTime.now();
    private String status = "APPLIED"; // APPLIED / SHORTLISTED / REJECTED / HIRED
}

