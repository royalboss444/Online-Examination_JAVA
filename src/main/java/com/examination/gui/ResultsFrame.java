package com.examination.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ResultsFrame extends JFrame {
    private static final Color PRIMARY_COLOR = new Color(63, 81, 181);
    private static final Color SUCCESS_COLOR = new Color(76, 175, 80);
    private static final Color WARNING_COLOR = new Color(255, 152, 0);
    private static final Color DANGER_COLOR = new Color(244, 67, 54);
    private static final Color BG_COLOR = new Color(245, 245, 245);
    private static final Color CARD_COLOR = Color.WHITE;
    
    public ResultsFrame(int total, int correct, int answered, double percentage) {
        initializeComponents();
        setupLayout(total, correct, answered, percentage);
    }
    
    private void initializeComponents() {
        setTitle("Exam Results - Online Examination System");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(BG_COLOR);
    }
    
    private void setupLayout(int total, int correct, int answered, double percentage) {
        setLayout(new BorderLayout());
        
        // Header panel
        JPanel headerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                Color headerColor = percentage >= 70 ? SUCCESS_COLOR : 
                                   percentage >= 50 ? WARNING_COLOR : DANGER_COLOR;
                
                GradientPaint gradient = new GradientPaint(
                    0, 0, headerColor,
                    0, getHeight(), headerColor.darker()
                );
                g2.setPaint(gradient);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        headerPanel.setPreferredSize(new Dimension(0, 150));
        headerPanel.setLayout(new BorderLayout());
        
        JLabel titleLabel = new JLabel("Exam Completed!", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(new EmptyBorder(20, 20, 10, 20));
        
        JLabel subtitleLabel = new JLabel("Your results are ready", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(255, 255, 255, 220));
        subtitleLabel.setBorder(new EmptyBorder(0, 20, 20, 20));
        
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(subtitleLabel, BorderLayout.SOUTH);
        
        // Main content panel
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(BG_COLOR);
        mainPanel.setBorder(new EmptyBorder(30, 40, 30, 40));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 10, 15, 10);
        
        // Score card
        JPanel scoreCard = createScoreCard(percentage, correct, total);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(scoreCard, gbc);
        
        // Stats panel
        JPanel statsPanel = createStatsPanel(total, correct, answered, percentage);
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        mainPanel.add(statsPanel, gbc);
        
        // Message panel
        JPanel messagePanel = createMessagePanel(percentage);
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        mainPanel.add(messagePanel, gbc);
        
        // Close button
        JButton closeButton = createCloseButton();
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 10, 10, 10);
        mainPanel.add(closeButton, gbc);
        
        add(headerPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
    }
    
    private JPanel createScoreCard(double percentage, int correct, int total) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                g2.setColor(CARD_COLOR);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                
                // Draw shadow
                g2.setColor(new Color(0, 0, 0, 15));
                g2.fillRoundRect(2, 2, getWidth(), getHeight(), 15, 15);
                
                g2.dispose();
            }
        };
        
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(30, 30, 30, 30));
        card.setPreferredSize(new Dimension(0, 120));
        
        JLabel scoreLabel = new JLabel(String.format("%.1f%%", percentage), SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Segoe UI", Font.BOLD, 48));
        
        Color scoreColor = percentage >= 70 ? SUCCESS_COLOR : 
                          percentage >= 50 ? WARNING_COLOR : DANGER_COLOR;
        scoreLabel.setForeground(scoreColor);
        
        JLabel detailLabel = new JLabel(correct + " out of " + total + " questions correct", SwingConstants.CENTER);
        detailLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        detailLabel.setForeground(new Color(117, 117, 117));
        detailLabel.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        card.add(scoreLabel, BorderLayout.CENTER);
        card.add(detailLabel, BorderLayout.SOUTH);
        
        return card;
    }
    
    private JPanel createStatsPanel(int total, int correct, int answered, double percentage) {
        JPanel statsPanel = new JPanel(new GridLayout(1, 3, 15, 0));
        statsPanel.setOpaque(false);
        
        statsPanel.add(createStatCard("Total Questions", String.valueOf(total), PRIMARY_COLOR));
        statsPanel.add(createStatCard("Correct Answers", String.valueOf(correct), SUCCESS_COLOR));
        statsPanel.add(createStatCard("Answered", String.valueOf(answered), WARNING_COLOR));
        
        return statsPanel;
    }
    
    private JPanel createStatCard(String label, String value, Color color) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                g2.setColor(CARD_COLOR);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                
                g2.setColor(new Color(0, 0, 0, 10));
                g2.fillRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 10, 10);
                
                g2.dispose();
            }
        };
        
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(20, 15, 20, 15));
        
        JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        valueLabel.setForeground(color);
        
        JLabel labelLabel = new JLabel(label, SwingConstants.CENTER);
        labelLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        labelLabel.setForeground(new Color(117, 117, 117));
        labelLabel.setBorder(new EmptyBorder(8, 0, 0, 0));
        
        card.add(valueLabel, BorderLayout.CENTER);
        card.add(labelLabel, BorderLayout.SOUTH);
        
        return card;
    }
    
    private JPanel createMessagePanel(double percentage) {
        JPanel messagePanel = new JPanel();
        messagePanel.setOpaque(false);
        messagePanel.setBorder(new EmptyBorder(10, 0, 10, 0));
        
        String message;
        Color messageColor;
        
        if (percentage >= 90) {
            message = "🏆 Excellent! Outstanding performance!";
            messageColor = SUCCESS_COLOR;
        } else if (percentage >= 70) {
            message = "✅ Good job! Well done!";
            messageColor = SUCCESS_COLOR;
        } else if (percentage >= 50) {
            message = "👍 Not bad! Keep practicing!";
            messageColor = WARNING_COLOR;
        } else {
            message = "💪 Keep learning! You can do better next time!";
            messageColor = DANGER_COLOR;
        }
        
        JLabel messageLabel = new JLabel(message, SwingConstants.CENTER);
        messageLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        messageLabel.setForeground(messageColor);
        
        messagePanel.add(messageLabel);
        return messagePanel;
    }
    
    private JButton createCloseButton() {
        JButton closeButton = new JButton("Close") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                Color btnColor = PRIMARY_COLOR;
                if (getModel().isPressed()) {
                    btnColor = PRIMARY_COLOR.darker();
                } else if (getModel().isRollover()) {
                    btnColor = PRIMARY_COLOR.brighter();
                }
                
                g2.setColor(btnColor);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                
                super.paintComponent(g);
            }
        };
        
        closeButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        closeButton.setForeground(Color.WHITE);
        closeButton.setBorderPainted(false);
        closeButton.setContentAreaFilled(false);
        closeButton.setFocusPainted(false);
        closeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeButton.setPreferredSize(new Dimension(150, 40));
        
        closeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        
        return closeButton;
    }
}

