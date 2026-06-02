package com.RMS.JobApplication.service.impl;

import com.RMS.JobApplication.model.Application;
import com.RMS.JobApplication.model.ApplicationStatus;
import com.RMS.JobApplication.repository.ApplicationRepository;
import com.RMS.JobApplication.service.ApplicationService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;

    public ApplicationServiceImpl(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    @Override
    public Application applyJob(Application application) {
        return applicationRepository.save(application);
    }

    @Override
    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    @Override
    public Application getApplicationById(Long id) {
        return applicationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Application not found with id : " + id));
    }

    @Override
    public Application updateStatus(Long id, ApplicationStatus status) {

        Application application = applicationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Application not found with id : " + id));

        application.setStatus(status);

        return applicationRepository.save(application);
    }

    @Override
    public void deleteApplication(Long id) {

        Application application = applicationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Application not found with id : " + id));

        applicationRepository.delete(application);
    }
}