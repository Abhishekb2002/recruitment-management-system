package com.RMS.JobApplication.service;

import com.RMS.JobApplication.model.InterviewFeedback;
import java.util.List;

public interface InterviewFeedbackService {

    InterviewFeedback createFeedback(
            InterviewFeedback feedback);

    List<InterviewFeedback> getAllFeedbacks();

    InterviewFeedback getFeedbackById(Long id);

    InterviewFeedback updateFeedback(
            Long id,
            InterviewFeedback feedback);

    void deleteFeedback(Long id);
}