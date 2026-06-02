package com.RMS.JobApplication.controller;

import com.RMS.JobApplication.model.InterviewFeedback;
import com.RMS.JobApplication.service.InterviewFeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interview-feedbacks")
@RequiredArgsConstructor
public class InterviewFeedbackController {

    private final InterviewFeedbackService interviewFeedbackService;

    // CREATE FEEDBACK
    @PostMapping
    public InterviewFeedback createFeedback(
            @RequestBody InterviewFeedback feedback) {

        return interviewFeedbackService.createFeedback(feedback);
    }

    // GET ALL FEEDBACKS
    @GetMapping
    public List<InterviewFeedback> getAllFeedbacks() {
        return interviewFeedbackService.getAllFeedbacks();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public InterviewFeedback getFeedbackById(@PathVariable Long id) {
        return interviewFeedbackService.getFeedbackById(id);
    }

    // UPDATE FEEDBACK
    @PutMapping("/{id}")
    public InterviewFeedback updateFeedback(
            @PathVariable Long id,
            @RequestBody InterviewFeedback feedback) {

        return interviewFeedbackService.updateFeedback(id, feedback);
    }

    // DELETE FEEDBACK
    @DeleteMapping("/{id}")
    public String deleteFeedback(@PathVariable Long id) {

        interviewFeedbackService.deleteFeedback(id);
        return "Interview Feedback deleted successfully";
    }
}