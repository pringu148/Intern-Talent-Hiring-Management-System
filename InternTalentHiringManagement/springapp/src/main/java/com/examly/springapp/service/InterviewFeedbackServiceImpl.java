package com.examly.springapp.service;

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.repository.InterviewFeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InterviewFeedbackServiceImpl implements InterviewFeedbackService {
    
    @Autowired
    private InterviewFeedbackRepository interviewFeedbackRepository;

    @Override
    public List<InterviewFeedback> getAllInterviewFeedbacks() {
        return interviewFeedbackRepository.findAll();
    }

    @Override
    public InterviewFeedback getInterviewFeedbackById(String id) {
        return interviewFeedbackRepository.findById(id).orElse(null);
    }

    @Override
    public InterviewFeedback saveInterviewFeedback(InterviewFeedback interviewFeedback) {
        return interviewFeedbackRepository.save(interviewFeedback);
    }

    @Override
    public InterviewFeedback updateInterviewFeedback(String id, InterviewFeedback interviewFeedback) {
        InterviewFeedback existing = interviewFeedbackRepository.findById(id).orElse(null);
        if (existing != null) {
            // Preserve the jobApplicationId if not provided in the update
            if (interviewFeedback.getJobApplicationId() == null || interviewFeedback.getJobApplicationId().isEmpty()) {
                interviewFeedback.setJobApplicationId(existing.getJobApplicationId());
            }
        }
        interviewFeedback.setFeedbackId(id);
        return interviewFeedbackRepository.save(interviewFeedback);
    }

    @Override
    public void deleteInterviewFeedback(String id) {
        interviewFeedbackRepository.deleteById(id);
    }

    @Override
    public List<InterviewFeedback> getFeedbacksByJobApplicationId(String jobApplicationId) {
        return interviewFeedbackRepository.findByJobApplicationId(jobApplicationId);
    }
}