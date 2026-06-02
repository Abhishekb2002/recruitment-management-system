package com.RMS.JobApplication.payload;


import com.RMS.JobApplication.model.EmploymentType;
import com.RMS.JobApplication.model.JobStatus;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class JobDto {

    @NotBlank(message = "Job title is required")
    @Size(min = 3, max = 100, message = "Title must be between 3 and 100 characters")
    private String title;

    @NotBlank(message = "Description is required")
    @Size(max = 3000, message = "Description cannot exceed 3000 characters")
    private String description;

    @NotBlank(message = "Location is required")
    private String location;

    @NotNull(message = "Salary is required")
    @Positive(message = "Salary must be greater than 0")
    private Double salary;

    @NotNull(message = "Experience is required")
    @Min(value = 0, message = "Experience cannot be negative")
    @Max(value = 30, message = "Experience cannot exceed 30 years")
    private Integer experienceRequired;

    @NotNull(message = "Vacancies are required")
    @Min(value = 1, message = "At least 1 vacancy required")
    private Integer vacancies;

    @NotBlank(message = "Company name is required")
    @Size(max = 100, message = "Company name cannot exceed 100 characters")
    private String companyName;

    @NotBlank(message = "Skills are required")
    private String skillsRequired;

    @NotNull(message = "Job status is required")
    private JobStatus status;

    @NotNull(message = "Employment type is required")
    private EmploymentType employmentType;
}