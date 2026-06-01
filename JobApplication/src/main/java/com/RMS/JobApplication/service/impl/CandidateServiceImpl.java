package com.RMS.JobApplication.service.impl;

import com.RMS.JobApplication.model.Candidate;
import com.RMS.JobApplication.repository.CandidateRepository;
import com.RMS.JobApplication.service.CandidateService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidateServiceImpl implements CandidateService {

    private final CandidateRepository candidateRepository;

    public CandidateServiceImpl(
            CandidateRepository candidateRepository) {

        this.candidateRepository = candidateRepository;
    }

    @Override
    public Candidate createCandidate(Candidate candidate) {
        return candidateRepository.save(candidate);
    }

    @Override
    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    @Override
    public Candidate getCandidateById(Long id) {

        return candidateRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Candidate not found with id " + id));
    }

    @Override
    public Candidate updateCandidate(
            Long id,
            Candidate updatedCandidate) {

        Candidate candidate =
                candidateRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Candidate not found"));

        candidate.setExperience(
                updatedCandidate.getExperience());

        candidate.setSkills(
                updatedCandidate.getSkills());

        candidate.setResumeUrl(
                updatedCandidate.getResumeUrl());

        candidate.setCurrentLocation(
                updatedCandidate.getCurrentLocation());

        return candidateRepository.save(candidate);
    }

    @Override
    public void deleteCandidate(Long id) {

        Candidate candidate =
                candidateRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Candidate not found"));

        candidateRepository.delete(candidate);
    }
}