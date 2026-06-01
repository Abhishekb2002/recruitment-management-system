
package com.RMS.JobApplication.model;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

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

    @Column(nullable = false)
    private String title;

    @Column(length = 3000)
    private String description;

    private String location;

    private Double salary;

    private Integer experienceRequired;

    private Integer vacancies;

    private String employmentType;

    private String companyName;

    private String skillsRequired;

    @Enumerated(EnumType.STRING)
    private JobStatus status;

    @Enumerated(EnumType.STRING)
    private EmploymentType employmentType;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}