package com.examly.springapp.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
public class InterviewFeedback {
    @Id
    private String feedbackId;
    private String content;
    
    @JsonProperty("isInternal")
    private boolean isInternal;
    
    private String interviewRound;
    private String jobApplicationId;
    private String userId;

    public InterviewFeedback() {}

    public String getFeedbackId() { return feedbackId; }
    public void setFeedbackId(String feedbackId) { this.feedbackId = feedbackId; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    @JsonProperty("isInternal")
    public boolean isInternal() { return isInternal; }
    
    @JsonProperty("isInternal")
    public void setInternal(boolean internal) { isInternal = internal; }

    public String getInterviewRound() { return interviewRound; }
    public void setInterviewRound(String interviewRound) { this.interviewRound = interviewRound; }

    public String getJobApplicationId() { return jobApplicationId; }
    public void setJobApplicationId(String jobApplicationId) { this.jobApplicationId = jobApplicationId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
}