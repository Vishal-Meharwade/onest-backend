package com.alumni.skill.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "alumni_profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlumniProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    @Column(unique = true, nullable = false)
    private String usn;  // Unique Student Number

    private String degreeCertificateUrl;
    private Boolean certificateVerified = false;

    private Integer yearOfPassing;
    private String mobileNumber;
    private String email;
    private String location;
    private Integer experience; // in years
    private String branch;
    private String qualification; // dropdown

    @OneToMany(mappedBy = "alumniProfile", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Skill> skills;
}