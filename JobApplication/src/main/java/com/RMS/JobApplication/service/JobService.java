package com.RMS.JobApplication.service;

import com.RMS.JobApplication.model.Job;
import com.RMS.JobApplication.payload.JobDto;

import java.util.List;

public interface JobService {
    Job createJob(JobDto jobDto);

    List<Job> getAllJobs();

    Job getJobById(Long id);

    Job updateJob(Long id, Job job);

    void deleteJob(Long id);
}
