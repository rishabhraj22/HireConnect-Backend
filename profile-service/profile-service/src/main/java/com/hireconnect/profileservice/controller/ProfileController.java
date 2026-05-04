package com.hireconnect.profileservice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hireconnect.profileservice.entity.CandidateProfile;
import com.hireconnect.profileservice.entity.RecruiterProfile;
import com.hireconnect.profileservice.service.ProfileService;

@RestController
@RequestMapping("/api/profiles")
@CrossOrigin(origins = "*")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    // ================= Candidate APIs =================

    @PostMapping("/candidate")
    public ResponseEntity<CandidateProfile> addCandidate(
            @RequestBody CandidateProfile profile) {
        return ResponseEntity.ok(profileService.addCandidateProfile(profile));
    }

    @GetMapping("/candidate/{id}")
    public ResponseEntity<CandidateProfile> getCandidateById(
            @PathVariable Long id) {
        return ResponseEntity.ok(profileService.getCandidateById(id));
    }

    @GetMapping("/candidate/email/{email}")
    public ResponseEntity<CandidateProfile> getCandidateByEmail(
            @PathVariable String email) {
        return ResponseEntity.ok(profileService.getCandidateByEmail(email));
    }

    @GetMapping("/candidate")
    public ResponseEntity<List<CandidateProfile>> getAllCandidates() {
        return ResponseEntity.ok(profileService.getAllCandidates());
    }

    @PutMapping("/candidate/{id}")
    public ResponseEntity<CandidateProfile> updateCandidate(
            @PathVariable Long id,
            @RequestBody CandidateProfile profile) {
        return ResponseEntity.ok(profileService.updateCandidate(id, profile));
    }

    @DeleteMapping("/candidate/{id}")
    public ResponseEntity<String> deleteCandidate(
            @PathVariable Long id) {
        profileService.deleteCandidate(id);
        return ResponseEntity.ok("Candidate deleted successfully");
    }

    // ================= Recruiter APIs =================

    @PostMapping("/recruiter")
    public ResponseEntity<RecruiterProfile> addRecruiter(
            @RequestBody RecruiterProfile profile) {
        return ResponseEntity.ok(profileService.addRecruiterProfile(profile));
    }

    @GetMapping("/recruiter/{id}")
    public ResponseEntity<RecruiterProfile> getRecruiterById(
            @PathVariable Long id) {
        return ResponseEntity.ok(profileService.getRecruiterById(id));
    }

    @GetMapping("/recruiter/email/{email}")
    public ResponseEntity<RecruiterProfile> getRecruiterByEmail(
            @PathVariable String email) {
        return ResponseEntity.ok(profileService.getRecruiterByEmail(email));
    }

    @GetMapping("/recruiter")
    public ResponseEntity<List<RecruiterProfile>> getAllRecruiters() {
        return ResponseEntity.ok(profileService.getAllRecruiters());
    }

    @PutMapping("/recruiter/{id}")
    public ResponseEntity<RecruiterProfile> updateRecruiter(
            @PathVariable Long id,
            @RequestBody RecruiterProfile profile) {
        return ResponseEntity.ok(profileService.updateRecruiter(id, profile));
    }

    @DeleteMapping("/recruiter/{id}")
    public ResponseEntity<String> deleteRecruiter(
            @PathVariable Long id) {
        profileService.deleteRecruiter(id);
        return ResponseEntity.ok("Recruiter deleted successfully");
    }
}