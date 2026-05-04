package com.hireconnect.profileservice.service;

import java.util.List;

import com.hireconnect.profileservice.entity.CandidateProfile;
import com.hireconnect.profileservice.entity.RecruiterProfile;

public interface ProfileService {

    // Candidate
    CandidateProfile addCandidateProfile(CandidateProfile profile);

    CandidateProfile getCandidateById(Long id);

    CandidateProfile getCandidateByEmail(String email);

    List<CandidateProfile> getAllCandidates();

    CandidateProfile updateCandidate(Long id, CandidateProfile profile);

    void deleteCandidate(Long id);

    // Recruiter
    RecruiterProfile addRecruiterProfile(RecruiterProfile profile);

    RecruiterProfile getRecruiterById(Long id);

    RecruiterProfile getRecruiterByEmail(String email);

    List<RecruiterProfile> getAllRecruiters();

    RecruiterProfile updateRecruiter(Long id, RecruiterProfile profile);

    void deleteRecruiter(Long id);
}