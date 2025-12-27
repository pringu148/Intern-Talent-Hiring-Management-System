package com.examly.springapp.service;

import com.examly.springapp.model.JobApplication;
import com.examly.springapp.repository.JobApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobApplicationServiceImpl implements JobApplicationService {
    
    @Autowired
    private JobApplicationRepository jobApplicationRepository;

    @Override
    public List<JobApplication> getAllJobApplications() {
        return jobApplicationRepository.findAll();
    }

    @Override
    public JobApplication getJobApplicationById(String id) {
        return jobApplicationRepository.findById(id).orElse(null);
    }

    @Override
    public JobApplication saveJobApplication(JobApplication jobApplication) {
        return jobApplicationRepository.save(jobApplication);
    }

    @Override
    public JobApplication updateJobApplication(String id, JobApplication jobApplication) {
        jobApplication.setApplicationId(id);
        return jobApplicationRepository.save(jobApplication);
    }

    @Override
    public void deleteJobApplication(String id) {
        jobApplicationRepository.deleteById(id);
    }
}