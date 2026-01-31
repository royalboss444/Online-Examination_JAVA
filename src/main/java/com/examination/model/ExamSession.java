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
}
