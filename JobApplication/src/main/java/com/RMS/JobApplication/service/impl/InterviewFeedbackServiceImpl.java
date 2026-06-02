package com.RMS.JobApplication.service.impl;

import com.RMS.JobApplication.model.InterviewFeedback;
import com.RMS.JobApplication.repository.InterviewFeedbackRepository;
import com.RMS.JobApplication.service.InterviewFeedbackService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InterviewFeedbackServiceImpl
        implements InterviewFeedbackService {

    private final InterviewFeedbackRepository repository;

    public InterviewFeedbackServiceImpl(
            InterviewFeedbackRepository repository) {

        this.repository = repository;
    }

    @Override
    public InterviewFeedback createFeedback(
            InterviewFeedback feedback) {

        return repository.save(feedback);
    }

    @Override
    public List<InterviewFeedback> getAllFeedbacks() {
        return repository.findAll();
    }

    @Override
    public InterviewFeedback getFeedbackById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Feedback not found"));
    }

    @Override
    public InterviewFeedback updateFeedback(
            Long id,
            InterviewFeedback updatedFeedback) {

        InterviewFeedback feedback =
                repository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Feedback not found"));

        feedback.setRating(updatedFeedback.getRating());
        feedback.setComments(updatedFeedback.getComments());
        feedback.setRecommendation(
                updatedFeedback.getRecommendation());

        return repository.save(feedback);
    }

    @Override
    public void deleteFeedback(Long id) {

        InterviewFeedback feedback =
                repository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Feedback not found"));

        repository.delete(feedback);
    }
}