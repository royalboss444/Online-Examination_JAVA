package com.examination.gui;

import com.examination.model.User;
import javax.swing.*;

public class ExamFrame extends JFrame {
    private User currentUser;
    private int durationMinutes;
    
    public ExamFrame(User user, int durationMinutes) {
        this.currentUser = user;
        this.durationMinutes = durationMinutes;
        setTitle("Online Examination");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
    }
}
