package com.alumni.job.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "jobs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String location;

    @ElementCollection
    private List<String> requiredSkills;

    private LocalDateTime postedDate = LocalDateTime.now();
    private String status = "OPEN"; // OPEN / CLOSED
    private Long employerId; // from auth-user-service
}
