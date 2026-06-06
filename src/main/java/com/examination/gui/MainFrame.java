package com.examination.gui;

import com.examination.model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MainFrame extends JFrame {
    private User currentUser;
    
    // Modern color scheme
    private static final Color PRIMARY_COLOR = new Color(63, 81, 181);
    private static final Color PRIMARY_DARK = new Color(48, 63, 159);
    private static final Color SUCCESS_COLOR = new Color(76, 175, 80);
    private static final Color DANGER_COLOR = new Color(244, 67, 54);
    private static final Color BG_COLOR = new Color(245, 245, 245);
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color TEXT_COLOR = new Color(33, 33, 33);
    
    public MainFrame(User user) {
        this.currentUser = user;
        initializeComponents();
        setupLayout();
        setupEventHandlers();
    }
    
    private void initializeComponents() {
        setTitle("Online Examination System - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 650);
        setLocationRelativeTo(null);
        setResizable(true);
        getContentPane().setBackground(BG_COLOR);
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Header panel with gradient
        JPanel headerPanel = createHeaderPanel();
        
        // Main content panel with cards
        JPanel mainPanel = createMainPanel();
        
        // Info panel
        JPanel infoPanel = createInfoPanel();
        
        add(headerPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
        add(infoPanel, BorderLayout.SOUTH);
    }
    
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                GradientPaint gradient = new GradientPaint(
                    0, 0, PRIMARY_COLOR,
                    0, getHeight(), PRIMARY_DARK
                );
                g2.setPaint(gradient);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        headerPanel.setPreferredSize(new Dimension(0, 140));
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBorder(new EmptyBorder(20, 30, 20, 30));
        
        JPanel headerContent = new JPanel(new BorderLayout());
        headerContent.setOpaque(false);
        
        JLabel welcomeLabel = new JLabel("Welcome, " + currentUser.getFullName() + "!");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        welcomeLabel.setForeground(Color.WHITE);
        
        JLabel emailLabel = new JLabel(currentUser.getEmail());
        emailLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        emailLabel.setForeground(new Color(255, 255, 255, 200));
        emailLabel.setBorder(new EmptyBorder(5, 0, 0, 0));
        
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setOpaque(false);
        leftPanel.add(welcomeLabel, BorderLayout.NORTH);
        leftPanel.add(emailLabel, BorderLayout.CENTER);
        
        headerContent.add(leftPanel, BorderLayout.WEST);
        headerPanel.add(headerContent, BorderLayout.CENTER);
        
        return headerPanel;
    }
    
    private JPanel createMainPanel() {
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(BG_COLOR);
        mainPanel.setBorder(new EmptyBorder(30, 30, 30, 30));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        
        // Start Exam Card
        JPanel examCard = createCard("Start Examination", 
            "Begin your online examination. You will have 30 minutes to complete the test.",
            SUCCESS_COLOR, new Color(SUCCESS_COLOR.getRed(), SUCCESS_COLOR.getGreen(), SUCCESS_COLOR.getBlue(), 20));
        examCard.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                startExam();
            }
        });
        
        // Update Profile Card
        JPanel profileCard = createCard("Update Profile", 
            "Manage your profile information and change your password.",
            PRIMARY_COLOR, new Color(PRIMARY_COLOR.getRed(), PRIMARY_COLOR.getGreen(), PRIMARY_COLOR.getBlue(), 20));
        profileCard.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                updateProfile();
            }
        });
        
        // Logout Card
        JPanel logoutCard = createCard("Logout", 
            "Sign out from the examination system.",
            DANGER_COLOR, new Color(DANGER_COLOR.getRed(), DANGER_COLOR.getGreen(), DANGER_COLOR.getBlue(), 20));
        logoutCard.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                logout();
            }
        });
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        mainPanel.add(examCard, gbc);
        
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.weightx = 0.5;
        mainPanel.add(profileCard, gbc);
        
        gbc.gridx = 1;
        mainPanel.add(logoutCard, gbc);
        
        // Add placeholder for balance
        JPanel placeholder = new JPanel();
        placeholder.setOpaque(false);
        gbc.gridx = 2;
        mainPanel.add(placeholder, gbc);
        
        return mainPanel;
    }
    
    private JPanel createCard(String title, String description, Color accentColor, Color bgTint) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Draw shadow
                g2.setColor(new Color(0, 0, 0, 10));
                g2.fillRoundRect(3, 3, getWidth() - 6, getHeight() - 6, 12, 12);
                
                // Draw card
                g2.setColor(CARD_COLOR);
                g2.fillRoundRect(0, 0, getWidth() - 3, getHeight() - 3, 12, 12);
                
                // Draw accent bar
                g2.setColor(accentColor);
                g2.fillRoundRect(0, 0, 5, getHeight() - 3, 12, 12);
                
                g2.dispose();
            }
        };
        
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(25, 25, 25, 25));
        card.setPreferredSize(new Dimension(250, 150));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(TEXT_COLOR);
        titleLabel.setBorder(new EmptyBorder(0, 0, 10, 0));
        
        JLabel descLabel = new JLabel("<html><div style='width:200px'>" + description + "</div></html>");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        descLabel.setForeground(new Color(117, 117, 117));
        
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setOpaque(false);
        contentPanel.add(titleLabel, BorderLayout.NORTH);
        contentPanel.add(descLabel, BorderLayout.CENTER);
        
        card.add(contentPanel, BorderLayout.CENTER);
        
        // Add hover effect
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                card.setBorder(new EmptyBorder(23, 23, 23, 23));
                card.repaint();
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                card.setBorder(new EmptyBorder(25, 25, 25, 25));
                card.repaint();
            }
        });
        
        return card;
    }
    
    private JPanel createInfoPanel() {
        JPanel infoPanel = new JPanel();
        infoPanel.setBackground(CARD_COLOR);
        infoPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(224, 224, 224)),
            new EmptyBorder(15, 30, 15, 30)
        ));
        
        JLabel infoLabel = new JLabel("<html><center>" +
            "<b>Exam Information:</b> Duration: 30 minutes &nbsp; | &nbsp; " +
            "Total Questions: 10 &nbsp; | &nbsp; " +
            "Question Type: Multiple Choice (MCQ)" +
            "</center></html>");
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        infoLabel.setForeground(new Color(117, 117, 117));
        
        infoPanel.add(infoLabel);
        return infoPanel;
    }
    
    private void setupEventHandlers() {
        // Handlers are set up in card creation
    }
    
    private void startExam() {
        int response = JOptionPane.showConfirmDialog(
            this,
            "<html><div style='width:400px; padding:10px;'>" +
            "<h3>Ready to Start?</h3>" +
            "<p>The exam will start now. You will have <b>30 minutes</b> to complete it.</p>" +
            "<p><b>Instructions:</b></p>" +
            "<ul>" +
            "<li>Once you start, the timer will begin immediately</li>" +
            "<li>Navigate between questions using Previous/Next buttons</li>" +
            "<li>You can change your answers anytime before submission</li>" +
            "<li>The exam will auto-submit when time expires</li>" +
            "</ul>" +
            "<p>Are you ready to begin?</p>" +
            "</div></html>",
            "Start Examination",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (response == JOptionPane.YES_OPTION) {
            ExamFrame examFrame = new ExamFrame(currentUser, 30);
            examFrame.setVisible(true);
        }
    }
    
    private void updateProfile() {
        ProfileFrame profileFrame = new ProfileFrame(currentUser);
        profileFrame.setVisible(true);
    }
    
    private void logout() {
        int response = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to logout?",
            "Confirm Logout",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (response == JOptionPane.YES_OPTION) {
            dispose();
            new LoginFrame().setVisible(true);
        }
    }
}
