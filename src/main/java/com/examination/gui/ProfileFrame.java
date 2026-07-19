package com.examination.gui;

import com.examination.model.User;
import javax.swing.*;

public class ProfileFrame extends JFrame {
    private User currentUser;
    
    public ProfileFrame(User user) {
        this.currentUser = user;
        setTitle("User Profile - Online Examination System");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(500, 450);
        setLocationRelativeTo(null);
    }
}
