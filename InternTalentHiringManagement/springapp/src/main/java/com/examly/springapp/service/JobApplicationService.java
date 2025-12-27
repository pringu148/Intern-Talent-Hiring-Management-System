package com.examly.springapp.service;

import com.examly.springapp.model.JobApplication;
import java.util.List;

public interface JobApplicationService {
    List<JobApplication> getAllJobApplications();
    JobApplication getJobApplicationById(String id);
    JobApplication saveJobApplication(JobApplication jobApplication);
    JobApplication updateJobApplication(String id, JobApplication jobApplication);
    void deleteJobApplication(String id);
}