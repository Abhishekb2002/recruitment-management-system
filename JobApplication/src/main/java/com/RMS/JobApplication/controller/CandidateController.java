package com.RMS.JobApplication.controller;

import com.RMS.JobApplication.model.Candidate;
import com.RMS.JobApplication.service.CandidateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    @Autowired
    private CandidateService candidateService;

//    private final CandidateService candidateService;
//
//    public CandidateController(
//            CandidateService candidateService) {
//        this.candidateService = candidateService;
//    }

    @PostMapping
    public Candidate createCandidate(
            @RequestBody Candidate candidate) {
        return candidateService.createCandidate(candidate);
    }

    @GetMapping
    public List<Candidate> getAllCandidates() {
        return candidateService.getAllCandidates();
    }

    @GetMapping("/{id}")
    public Candidate getCandidateById(
            @PathVariable Long id) {
        return candidateService.getCandidateById(id);
    }

    @PutMapping("/{id}")
    public Candidate updateCandidate(
            @PathVariable Long id,
            @RequestBody Candidate candidate) {
        return candidateService.updateCandidate(id, candidate);
    }

    @DeleteMapping("/{id}")
    public String deleteCandidate(
            @PathVariable Long id) {

        candidateService.deleteCandidate(id);

        return "Candidate deleted successfully";
    }
}