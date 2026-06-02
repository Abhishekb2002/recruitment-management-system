package com.RMS.JobApplication.service;

import com.RMS.JobApplication.model.Interview;

import java.util.List;

public interface InterviewService {

    Interview createInterview(Interview interview);

    List<Interview> getAllInterviews();

    Interview getInterviewById(Long id);

    Interview updateInterview(Long id, Interview interview);

    void deleteInterview(Long id);
}