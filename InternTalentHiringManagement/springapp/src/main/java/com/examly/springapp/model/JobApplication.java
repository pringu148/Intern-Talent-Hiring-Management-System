package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class JobApplication {
    @Id
    private String applicationId;
    private String coverLetter;
    private String resumeUrl;
    private String status;
    private String priority;
    private String userId;
    private String jobPositionId;

    public JobApplication() {}

    public String getApplicationId() { return applicationId; }
    public void setApplicationId(String applicationId) { this.applicationId = applicationId; }

    public String getCoverLetter() { return coverLetter; }
    public void setCoverLetter(String coverLetter) { this.coverLetter = coverLetter; }

    public String getResumeUrl() { return resumeUrl; }
    public void setResumeUrl(String resumeUrl) { this.resumeUrl = resumeUrl; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getJobPositionId() { return jobPositionId; }
    public void setJobPositionId(String jobPositionId) { this.jobPositionId = jobPositionId; }
}