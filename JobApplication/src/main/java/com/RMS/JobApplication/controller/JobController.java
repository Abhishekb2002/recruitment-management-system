package com.RMS.JobApplication.controller;

import com.RMS.JobApplication.model.Job;
import com.RMS.JobApplication.payload.ApiResponse;
import com.RMS.JobApplication.payload.JobDto;
import com.RMS.JobApplication.service.JobService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;

    // 🔴 MODIFIED: Switched from @Autowired field injection to constructor injection (BEST PRACTICE)
    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    // ==========================
    // CREATE JOB
    // ==========================
    @PostMapping
    public ApiResponse createJob(@Valid @RequestBody JobDto jobDto) {

        // 🔴 MODIFIED: No try-catch (handled by GlobalExceptionHandler)
        Job created = jobService.createJob(jobDto);

        return new ApiResponse("Job created successfully", 201, created);
    }

    // ==========================
    // GET ALL JOBS
    // ==========================
    @GetMapping
    public ApiResponse getAllJobs() {

        List<Job> jobs = jobService.getAllJobs();

        return new ApiResponse("Jobs fetched successfully", 200, jobs);
    }

    // ==========================
    // GET JOB BY ID
    // ==========================
    @GetMapping("/{id}")
    public ApiResponse getJobById(@PathVariable Long id) {

        // 🔴 MODIFIED: If job not found → exception handled globally
        Job job = jobService.getJobById(id);

        return new ApiResponse("Job found", 200, job);
    }

    // ==========================
    // UPDATE JOB
    // ==========================
    @PutMapping("/{id}")
    public ApiResponse updateJob(
            @PathVariable Long id,
            @RequestBody Job job) {

        Job updated = jobService.updateJob(id, job);

        return new ApiResponse("Job updated successfully", 200, updated);
    }

    // ==========================
    // DELETE JOB
    // ==========================
    @DeleteMapping("/{id}")
    public ApiResponse deleteJob(@PathVariable Long id) {

        jobService.deleteJob(id);

        // 🔴 MODIFIED: Return structured response instead of String
        return new ApiResponse("Job deleted successfully", 200, null);
    }
}