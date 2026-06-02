package com.RMS.JobApplication.service.impl;

import com.RMS.JobApplication.model.Job;
import com.RMS.JobApplication.payload.JobDto;
import com.RMS.JobApplication.repository.JobRepository;
import com.RMS.JobApplication.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobServiceImpl implements JobService {

    @Autowired
    private JobRepository jobRepository;

//    private final JobRepository jobRepository;
//
//    public JobServiceImpl(JobRepository jobRepository) {
//        this.jobRepository = jobRepository;
//    }

    @Override
    public Job createJob(JobDto jobDto) {
        Job job= new Job();
        job.setCompanyName(jobDto.getCompanyName());
        job.setTitle(jobDto.getTitle());
        job.setDescription(jobDto.getDescription());
        job.setLocation(jobDto.getLocation());
        job.setSalary(jobDto.getSalary());
        job.setExperienceRequired(jobDto.getExperienceRequired());
        job.setVacancies(jobDto.getVacancies());
        job.setSkillsRequired(jobDto.getSkillsRequired());
        job.setStatus(jobDto.getStatus());
        job.setEmploymentType(jobDto.getEmploymentType());

        return jobRepository.save(job);
    }

    @Override
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    @Override
    public Job getJobById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Job not found with id : " + id));
    }

    @Override
    public Job updateJob(Long id, Job updatedJob) {

        Job existingJob = jobRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Job not found with id : " + id));

        existingJob.setTitle(updatedJob.getTitle());
        existingJob.setDescription(updatedJob.getDescription());
        existingJob.setLocation(updatedJob.getLocation());
        existingJob.setSalary(updatedJob.getSalary());
        existingJob.setExperienceRequired(updatedJob.getExperienceRequired());
        existingJob.setVacancies(updatedJob.getVacancies());
        existingJob.setCompanyName(updatedJob.getCompanyName());

        return jobRepository.save(existingJob);
    }

    @Override
    public void deleteJob(Long id) {

        Job existingJob = jobRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Job not found with id : " + id));

        jobRepository.delete(existingJob);
    }
}