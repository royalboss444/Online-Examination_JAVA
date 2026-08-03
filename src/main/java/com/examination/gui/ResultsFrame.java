package com.examination.gui;

import javax.swing.*;

public class ResultsFrame extends JFrame {
    public ResultsFrame(int total, int correct, int answered, double percentage) {
        setTitle("Exam Results - Online Examination System");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);
        setResizable(false);
    }
}
