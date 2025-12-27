package com.examly.springapp.service;

import com.examly.springapp.model.InterviewFeedback;
import java.util.List;

public interface InterviewFeedbackService {
    List<InterviewFeedback> getAllInterviewFeedbacks();
    InterviewFeedback getInterviewFeedbackById(String id);
    InterviewFeedback saveInterviewFeedback(InterviewFeedback interviewFeedback);
    InterviewFeedback updateInterviewFeedback(String id, InterviewFeedback interviewFeedback);
    void deleteInterviewFeedback(String id);
    List<InterviewFeedback> getFeedbacksByJobApplicationId(String jobApplicationId);
}