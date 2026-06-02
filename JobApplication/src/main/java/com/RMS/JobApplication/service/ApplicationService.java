package com.RMS.JobApplication.service;

import com.RMS.JobApplication.model.Application;
import com.RMS.JobApplication.model.ApplicationStatus;

import java.util.List;

public interface ApplicationService {

    Application applyJob(Application application);

    List<Application> getAllApplications();

    Application getApplicationById(Long id);

    Application updateStatus(Long id,
                             ApplicationStatus status);

    void deleteApplication(Long id);
}