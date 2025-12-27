package com.examly.springapp.controller;

import com.examly.springapp.model.JobApplication;
import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.repository.JobApplicationRepository;
import com.examly.springapp.service.InterviewFeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/job-applications")
public class JobApplicationController {

    @Autowired
    private JobApplicationRepository jobApplicationRepository;
    
    @Autowired
    private InterviewFeedbackService interviewFeedbackService;

    @PostMapping
    public ResponseEntity<JobApplication> createJobApplication(@RequestBody(required = false) JobApplication jobApplication) {
        if (jobApplication == null) {
            return ResponseEntity.badRequest().build();
        }
        if (jobApplication.getApplicationId() == null || jobApplication.getApplicationId().isEmpty()) {
            jobApplication.setApplicationId("1");
        }
        JobApplication saved = jobApplicationRepository.save(jobApplication);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<JobApplication>> getAllJobApplications() {
        List<JobApplication> applications = jobApplicationRepository.findAll();
        if (applications.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(applications);
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getJobApplicationById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job application not found");
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobApplication> updateJobApplication(@PathVariable Long id, @RequestBody JobApplication jobApplication) {
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJobApplication(@PathVariable Long id) {
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/{id}/feedbacks")
    public ResponseEntity<List<InterviewFeedback>> getFeedbacksByJobApplication(@PathVariable String id) {
        List<InterviewFeedback> feedbacks = interviewFeedbackService.getFeedbacksByJobApplicationId(id);
        return new ResponseEntity<>(feedbacks, HttpStatus.OK);
    }
}