package com.RMS.JobApplication.repository;

import com.RMS.JobApplication.model.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CandidateRepository extends JpaRepository<Candidate,Long> {
}
