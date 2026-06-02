package com.RMS.JobApplication.service.impl;

import com.RMS.JobApplication.model.Interview;
import com.RMS.JobApplication.repository.InterviewRepository;
import com.RMS.JobApplication.service.InterviewService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InterviewServiceImpl implements InterviewService {

    private final InterviewRepository interviewRepository;

    public InterviewServiceImpl(InterviewRepository interviewRepository) {
        this.interviewRepository = interviewRepository;
    }

    @Override
    public Interview createInterview(Interview interview) {
        return interviewRepository.save(interview);
    }

    @Override
    public List<Interview> getAllInterviews() {
        return interviewRepository.findAll();
    }

    @Override
    public Interview getInterviewById(Long id) {
        return interviewRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Interview not found"));
    }

    @Override
    public Interview updateInterview(Long id, Interview updatedInterview) {

        Interview interview = interviewRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Interview not found"));

        interview.setInterviewDate(updatedInterview.getInterviewDate());
        interview.setInterviewMode(updatedInterview.getInterviewMode());
        interview.setMeetingLink(updatedInterview.getMeetingLink());
        interview.setInterviewerName(updatedInterview.getInterviewerName());

        return interviewRepository.save(interview);
    }

    @Override
    public void deleteInterview(Long id) {

        Interview interview = interviewRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Interview not found"));

        interviewRepository.delete(interview);
    }
}
