package com.hireconnect.profileservice.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hireconnect.profileservice.entity.CandidateProfile;
import com.hireconnect.profileservice.entity.RecruiterProfile;
import com.hireconnect.profileservice.repository.CandidateProfileRepository;
import com.hireconnect.profileservice.repository.RecruiterProfileRepository;
import com.hireconnect.profileservice.service.ProfileService;

@Service
public class ProfileServiceImpl implements ProfileService {

    private final CandidateProfileRepository candidateRepo;
    private final RecruiterProfileRepository recruiterRepo;

    public ProfileServiceImpl(CandidateProfileRepository candidateRepo,
                              RecruiterProfileRepository recruiterRepo) {
        this.candidateRepo = candidateRepo;
        this.recruiterRepo = recruiterRepo;
    }

    // Candidate
    @Override
    public CandidateProfile addCandidateProfile(CandidateProfile profile) {
        return candidateRepo.save(profile);
    }

    @Override
    public CandidateProfile getCandidateById(Long id) {
        return candidateRepo.findById(id).orElseThrow();
    }

    @Override
    public CandidateProfile getCandidateByEmail(String email) {
        return candidateRepo.findByEmail(email).orElseThrow();
    }

    @Override
    public List<CandidateProfile> getAllCandidates() {
        return candidateRepo.findAll();
    }

    @Override
    public CandidateProfile updateCandidate(Long id, CandidateProfile profile) {
        profile.setProfileId(id);
        return candidateRepo.save(profile);
    }

    @Override
    public void deleteCandidate(Long id) {
        candidateRepo.deleteById(id);
    }

    // Recruiter
    @Override
    public RecruiterProfile addRecruiterProfile(RecruiterProfile profile) {
        return recruiterRepo.save(profile);
    }

    @Override
    public RecruiterProfile getRecruiterById(Long id) {
        return recruiterRepo.findById(id).orElseThrow();
    }

    @Override
    public RecruiterProfile getRecruiterByEmail(String email) {
        return recruiterRepo.findByEmail(email).orElseThrow();
    }

    @Override
    public List<RecruiterProfile> getAllRecruiters() {
        return recruiterRepo.findAll();
    }

    @Override
    public RecruiterProfile updateRecruiter(Long id, RecruiterProfile profile) {
        profile.setProfileId(id);
        return recruiterRepo.save(profile);
    }

    @Override
    public void deleteRecruiter(Long id) {
        recruiterRepo.deleteById(id);
    }
}