package com.examination.gui;

import com.examination.model.User;
import javax.swing.*;

public class MainFrame extends JFrame {
    private User currentUser;
    
    public MainFrame(User user) {
        this.currentUser = user;
        setTitle("Online Examination System - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
    }
}
