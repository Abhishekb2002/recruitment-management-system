package com.RMS.JobApplication.controller;

import com.RMS.JobApplication.model.Application;
import com.RMS.JobApplication.model.ApplicationStatus;
import com.RMS.JobApplication.service.ApplicationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    // Apply for Job commited by abhi added new learning pull request
    @PostMapping
    public Application applyJob(@RequestBody Application application) {
        return applicationService.applyJob(application);
    }

    // Get All Applications
    @GetMapping
    public List<Application> getAllApplications() {
        return applicationService.getAllApplications();
    }

    // Get Application By Id
    @GetMapping("/{id}")
    public Application getApplicationById(@PathVariable Long id) {
        return applicationService.getApplicationById(id);
    }

    // Update Application Status
    @PutMapping("/{id}")
    public Application updateStatus(
            @PathVariable Long id,
            @RequestParam ApplicationStatus status) {

        return applicationService.updateStatus(id, status);
    }

    // Delete Application
    @DeleteMapping("/{id}")
    public String deleteApplication(@PathVariable Long id) {

        applicationService.deleteApplication(id);

        return "Application deleted successfully";
    }
}
