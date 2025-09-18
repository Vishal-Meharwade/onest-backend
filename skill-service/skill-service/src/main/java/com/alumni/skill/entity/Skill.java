package com.alumni.skill.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "skills")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Skill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String skillName;
    private String level; // Beginner / Intermediate / Expert
    private Boolean verified = false;

    @ElementCollection
    private List<String> endorsements = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "alumni_id")
    private AlumniProfile alumniProfile;
}