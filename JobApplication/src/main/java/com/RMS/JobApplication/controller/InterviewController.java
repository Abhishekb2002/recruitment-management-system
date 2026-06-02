package com.RMS.JobApplication.controller;

import com.RMS.JobApplication.model.Interview;
import com.RMS.JobApplication.service.InterviewService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interviews")
public class InterviewController {
    
    private final InterviewService interviewService;

    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;
    }

    @PostMapping
    public Interview createInterview(
            @RequestBody Interview interview) {

        return interviewService.createInterview(interview);
    }

    @GetMapping
    public List<Interview> getAllInterviews() {
        return interviewService.getAllInterviews();
    }

    @GetMapping("/{id}")
    public Interview getInterviewById(
            @PathVariable Long id) {

        return interviewService.getInterviewById(id);
    }

    @PutMapping("/{id}")
    public Interview updateInterview(
            @PathVariable Long id,
            @RequestBody Interview interview) {

        return interviewService.updateInterview(id, interview);
    }

    @DeleteMapping("/{id}")
    public String deleteInterview(
            @PathVariable Long id) {

        interviewService.deleteInterview(id);

        return "Interview deleted successfully";
    }
}