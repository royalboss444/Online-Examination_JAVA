package com.examination.model;

import java.util.HashMap;
import java.util.Map;

public class ExamSession {
    private int userId;
    private Map<Integer, String> answers;
    private long startTime;
    private int durationMinutes;
    
    public ExamSession(int userId, int durationMinutes) {
        this.userId = userId;
        this.durationMinutes = durationMinutes;
        this.answers = new HashMap<>();
        this.startTime = System.currentTimeMillis();
    }
    
    public int getUserId() {
        return userId;
    }
    
    public void setUserId(int userId) {
        this.userId = userId;
    }
    
    public Map<Integer, String> getAnswers() {
        return answers;
    }
    
    public void setAnswer(int questionId, String answer) {
        answers.put(questionId, answer);
    }
    
    public String getAnswer(int questionId) {
        return answers.getOrDefault(questionId, null);
    }
}
