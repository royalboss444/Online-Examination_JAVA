package com.examination.gui;

import com.examination.database.DatabaseManager;
import com.examination.model.ExamSession;
import com.examination.model.Question;
import com.examination.model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.List;

public class ExamFrame extends JFrame {
    private User currentUser;
    private ExamSession examSession;
    private List<Question> questions;
    private DatabaseManager dbManager;
    
    private JLabel timerLabel;
    private JProgressBar progressBar;
    private JLabel questionNumberLabel;
    private JTextArea questionTextArea;
    private JRadioButton optionA, optionB, optionC, optionD;
    private ButtonGroup optionGroup;
    private JButton previousButton;
    private JButton nextButton;
    private JButton submitButton;
    private JButton clearButton;
    private JPanel questionNavPanel;
    private JButton[] questionButtons;
    
    private int currentQuestionIndex = 0;
    private Timer timer;
    
    // Color scheme
    private static final Color PRIMARY_COLOR = new Color(63, 81, 181);
    private static final Color SUCCESS_COLOR = new Color(76, 175, 80);
    private static final Color DANGER_COLOR = new Color(244, 67, 54);
    private static final Color WARNING_COLOR = new Color(255, 152, 0);
    private static final Color BG_COLOR = new Color(245, 245, 245);
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color TEXT_COLOR = new Color(33, 33, 33);
    
    public ExamFrame(User user, int durationMinutes) {
        this.currentUser = user;
        this.examSession = new ExamSession(user.getId(), durationMinutes);
        this.dbManager = DatabaseManager.getInstance();
        
        if (loadQuestions()) {
            initializeComponents();
            setupLayout();
            setupEventHandlers();
            startTimer();
            displayQuestion(0);
            updateQuestionNavigation();
        }
    }
    
    private boolean loadQuestions() {
        try {
            questions = dbManager.getAllQuestions();
            if (questions == null || questions.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No questions available in the database.", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error loading questions: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
    
    private void initializeComponents() {
        setTitle("Online Examination - " + currentUser.getFullName());
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(1200, 750);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_COLOR);
        
        // Timer label with better styling
        timerLabel = new JLabel("Time Remaining: --:--");
        timerLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        timerLabel.setForeground(DANGER_COLOR);
        
        // Progress bar
        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        progressBar.setForeground(SUCCESS_COLOR);
        progressBar.setBackground(new Color(224, 224, 224));
        progressBar.setBorderPainted(false);
        progressBar.setPreferredSize(new Dimension(0, 30));
        
        questionNumberLabel = new JLabel();
        questionNumberLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        questionNumberLabel.setForeground(TEXT_COLOR);
        
        // Question text area with better styling
        questionTextArea = new JTextArea(4, 50);
        questionTextArea.setEditable(false);
        questionTextArea.setWrapStyleWord(true);
        questionTextArea.setLineWrap(true);
        questionTextArea.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        questionTextArea.setBorder(new EmptyBorder(15, 15, 15, 15));
        questionTextArea.setBackground(CARD_COLOR);
        questionTextArea.setForeground(TEXT_COLOR);
        
        // Radio buttons with better styling
        optionA = createStyledRadioButton();
        optionB = createStyledRadioButton();
        optionC = createStyledRadioButton();
        optionD = createStyledRadioButton();
        
        optionGroup = new ButtonGroup();
        optionGroup.add(optionA);
        optionGroup.add(optionB);
        optionGroup.add(optionC);
        optionGroup.add(optionD);
        
        // Buttons with modern styling
        previousButton = createStyledButton("◀ Previous", PRIMARY_COLOR);
        nextButton = createStyledButton("Next ▶", PRIMARY_COLOR);
        submitButton = createStyledButton("Submit Exam", DANGER_COLOR);
        clearButton = createStyledButton("Clear", new Color(117, 117, 117));
        
        // Question navigation buttons - will be created after questions are loaded
        questionButtons = new JButton[questions.size()];
        for (int i = 0; i < questions.size(); i++) {
            questionButtons[i] = createQuestionNavButton(i + 1);
        }
        
        // Handle window closing
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                int response = JOptionPane.showConfirmDialog(
                    ExamFrame.this,
                    "Are you sure you want to close the exam? Your progress will be saved.",
                    "Confirm Exit",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
                );
                if (response == JOptionPane.YES_OPTION) {
                    closeExam();
                }
            }
        });
    }
    
    private JRadioButton createStyledRadioButton() {
        JRadioButton radio = new JRadioButton();
        radio.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        radio.setBackground(CARD_COLOR);
        radio.setForeground(TEXT_COLOR);
        radio.setBorder(new EmptyBorder(10, 5, 10, 5));
        radio.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return radio;
    }
    
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                Color btnColor = color;
                if (getModel().isPressed()) {
                    btnColor = color.darker();
                } else if (getModel().isRollover()) {
                    btnColor = color.brighter();
                }
                
                g2.setColor(btnColor);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);
                g2.dispose();
                
                super.paintComponent(g);
            }
        };
        
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(120, 35));
        
        return button;
    }
    
    private JButton createQuestionNavButton(int questionNum) {
        JButton button = new JButton(String.valueOf(questionNum)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                Color btnColor = new Color(224, 224, 224);
                Color textColor = TEXT_COLOR;
                
                if (questionNum - 1 == currentQuestionIndex) {
                    btnColor = PRIMARY_COLOR;
                    textColor = Color.WHITE;
                } else if (examSession.getAnswer(questions.get(questionNum - 1).getId()) != null) {
                    btnColor = SUCCESS_COLOR;
                    textColor = Color.WHITE;
                }
                
                // Set the foreground color based on the textColor variable
                setForeground(textColor);
                
                if (getModel().isPressed()) {
                    btnColor = btnColor.darker();
                } else if (getModel().isRollover() && questionNum - 1 != currentQuestionIndex) {
                    btnColor = new Color(200, 200, 200);
                }
                
                g2.setColor(btnColor);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 5, 5);
                g2.dispose();
                
                super.paintComponent(g);
            }
        };
        
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(TEXT_COLOR);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(40, 35));
        
        final int qNum = questionNum;
        button.addActionListener(e -> {
            saveCurrentAnswer();
            displayQuestion(qNum - 1);
            updateQuestionNavigation();
        });
        
        return button;
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Top panel with timer and progress
        JPanel topPanel = createTopPanel();
        
        // Center panel with question and options
        JPanel centerPanel = createCenterPanel();
        
        // Right panel with question navigation
        JPanel rightPanel = createQuestionNavigationPanel();
        
        // Bottom panel with buttons
        JPanel bottomPanel = createBottomPanel();
        
        // Main content area
        JPanel mainContent = new JPanel(new BorderLayout());
        mainContent.setBackground(BG_COLOR);
        mainContent.setBorder(new EmptyBorder(10, 10, 10, 10));
        mainContent.add(centerPanel, BorderLayout.CENTER);
        mainContent.add(rightPanel, BorderLayout.EAST);
        
        add(topPanel, BorderLayout.NORTH);
        add(mainContent, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }
    
    private JPanel createTopPanel() {
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(CARD_COLOR);
        topPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(224, 224, 224)),
            new EmptyBorder(15, 20, 15, 20)
        ));
        
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        leftPanel.setOpaque(false);
        leftPanel.add(timerLabel);
        leftPanel.add(Box.createHorizontalStrut(20));
        leftPanel.add(questionNumberLabel);
        
        topPanel.add(leftPanel, BorderLayout.WEST);
        topPanel.add(progressBar, BorderLayout.CENTER);
        
        return topPanel;
    }
    
    private JPanel createCenterPanel() {
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(BG_COLOR);
        centerPanel.setBorder(new EmptyBorder(20, 20, 20, 10));
        
        // Question panel
        JPanel questionPanel = new JPanel(new BorderLayout());
        questionPanel.setBackground(CARD_COLOR);
        questionPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(224, 224, 224), 1, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel questionLabel = new JLabel("Question");
        questionLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        questionLabel.setForeground(PRIMARY_COLOR);
        questionLabel.setBorder(new EmptyBorder(0, 0, 10, 0));
        
        JScrollPane questionScroll = new JScrollPane(questionTextArea);
        questionScroll.setBorder(null);
        questionScroll.setBackground(CARD_COLOR);
        
        questionPanel.add(questionLabel, BorderLayout.NORTH);
        questionPanel.add(questionScroll, BorderLayout.CENTER);
        
        // Options panel
        JPanel optionsPanel = new JPanel(new GridLayout(4, 1, 12, 12));
        optionsPanel.setBackground(CARD_COLOR);
        optionsPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(224, 224, 224), 1, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel optionsLabel = new JLabel("Select Your Answer");
        optionsLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        optionsLabel.setForeground(PRIMARY_COLOR);
        optionsLabel.setBorder(new EmptyBorder(0, 0, 15, 0));
        
        JPanel optionsContent = new JPanel(new GridLayout(4, 1, 12, 12));
        optionsContent.setOpaque(false);
        optionsContent.add(optionA);
        optionsContent.add(optionB);
        optionsContent.add(optionC);
        optionsContent.add(optionD);
        
        optionsPanel.add(optionsLabel);
        optionsPanel.add(optionsContent);
        
        centerPanel.add(questionPanel, BorderLayout.NORTH);
        centerPanel.add(optionsPanel, BorderLayout.CENTER);
        
        return centerPanel;
    }
    
    private JPanel createQuestionNavigationPanel() {
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(CARD_COLOR);
        rightPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(224, 224, 224), 1, true),
            new EmptyBorder(20, 15, 20, 15)
        ));
        rightPanel.setPreferredSize(new Dimension(200, 0));
        
        JLabel navLabel = new JLabel("Questions");
        navLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        navLabel.setForeground(PRIMARY_COLOR);
        navLabel.setBorder(new EmptyBorder(0, 0, 15, 0));
        
        questionNavPanel = new JPanel(new GridLayout(0, 5, 8, 8));
        questionNavPanel.setOpaque(false);
        
        for (JButton btn : questionButtons) {
            questionNavPanel.add(btn);
        }
        
        JScrollPane scrollPane = new JScrollPane(questionNavPanel);
        scrollPane.setBorder(null);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        
        JPanel navContent = new JPanel(new BorderLayout());
        navContent.setOpaque(false);
        navContent.add(navLabel, BorderLayout.NORTH);
        navContent.add(scrollPane, BorderLayout.CENTER);
        
        JLabel legendLabel = new JLabel("<html><small>" +
            "<font color='#3F51B5'>●</font> Current &nbsp;" +
            "<font color='#4CAF50'>●</font> Answered &nbsp;" +
            "<font color='#E0E0E0'>●</font> Unanswered" +
            "</small></html>");
        legendLabel.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        rightPanel.add(navContent, BorderLayout.CENTER);
        rightPanel.add(legendLabel, BorderLayout.SOUTH);
        
        return rightPanel;
    }
    
    private JPanel createBottomPanel() {
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        bottomPanel.setBackground(CARD_COLOR);
        bottomPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(2, 0, 0, 0, new Color(224, 224, 224)),
            new EmptyBorder(15, 20, 15, 20)
        ));
        
        bottomPanel.add(previousButton);
        bottomPanel.add(clearButton);
        bottomPanel.add(nextButton);
        bottomPanel.add(Box.createHorizontalStrut(30));
        bottomPanel.add(submitButton);
        
        return bottomPanel;
    }
    
    private void setupEventHandlers() {
        previousButton.addActionListener(e -> {
            saveCurrentAnswer();
            if (currentQuestionIndex > 0) {
                displayQuestion(currentQuestionIndex - 1);
                updateQuestionNavigation();
            }
        });
        
        nextButton.addActionListener(e -> {
            saveCurrentAnswer();
            if (currentQuestionIndex < questions.size() - 1) {
                displayQuestion(currentQuestionIndex + 1);
                updateQuestionNavigation();
            }
        });
        
        submitButton.addActionListener(e -> {
            int response = JOptionPane.showConfirmDialog(
                ExamFrame.this,
                "Are you sure you want to submit the exam?",
                "Confirm Submission",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );
            if (response == JOptionPane.YES_OPTION) {
                submitExam();
            }
        });
        
        clearButton.addActionListener(e -> {
            optionGroup.clearSelection();
            examSession.setAnswer(questions.get(currentQuestionIndex).getId(), null);
            updateQuestionNavigation();
        });
    }
    
    private void displayQuestion(int index) {
        if (index < 0 || index >= questions.size()) {
            return;
        }
        
        currentQuestionIndex = index;
        Question question = questions.get(index);
        
        questionNumberLabel.setText("Question " + (index + 1) + " of " + questions.size());
        questionTextArea.setText(question.getQuestionText());
        
        optionA.setText("A) " + question.getOptionA());
        optionB.setText("B) " + question.getOptionB());
        optionC.setText("C) " + question.getOptionC());
        optionD.setText("D) " + question.getOptionD());
        
        // Load saved answer
        String savedAnswer = examSession.getAnswer(question.getId());
        optionGroup.clearSelection();
        if (savedAnswer != null) {
            switch (savedAnswer) {
                case "A": optionA.setSelected(true); break;
                case "B": optionB.setSelected(true); break;
                case "C": optionC.setSelected(true); break;
                case "D": optionD.setSelected(true); break;
            }
        }
        
        // Update button states
        previousButton.setEnabled(index > 0);
        nextButton.setEnabled(index < questions.size() - 1);
        
        // Update progress
        updateProgress();
    }
    
    private void updateProgress() {
        int answered = 0;
        for (Question q : questions) {
            if (examSession.getAnswer(q.getId()) != null) {
                answered++;
            }
        }
        int progress = (int) ((answered * 100.0) / questions.size());
        progressBar.setValue(progress);
        progressBar.setString("Progress: " + answered + "/" + questions.size() + " answered");
    }
    
    private void updateQuestionNavigation() {
        if (questionButtons != null) {
            for (int i = 0; i < questionButtons.length; i++) {
                questionButtons[i].repaint();
            }
        }
        updateProgress();
    }
    
    private void saveCurrentAnswer() {
        Question question = questions.get(currentQuestionIndex);
        String answer = null;
        
        if (optionA.isSelected()) answer = "A";
        else if (optionB.isSelected()) answer = "B";
        else if (optionC.isSelected()) answer = "C";
        else if (optionD.isSelected()) answer = "D";
        
        examSession.setAnswer(question.getId(), answer);
        updateQuestionNavigation();
    }
    
    private void startTimer() {
        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                long remaining = examSession.getRemainingTimeMillis();
                if (remaining <= 0) {
                    timer.stop();
                    autoSubmit();
                } else {
                    updateTimerDisplay(remaining);
                }
            }
        });
        timer.start();
    }
    
    private void updateTimerDisplay(long remainingMillis) {
        long totalSeconds = remainingMillis / 1000;
        long hours = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;
        long seconds = totalSeconds % 60;
        
        String timeText;
        if (hours > 0) {
            timeText = String.format("Time Remaining: %02d:%02d:%02d", hours, minutes, seconds);
        } else {
            timeText = String.format("Time Remaining: %02d:%02d", minutes, seconds);
        }
        timerLabel.setText(timeText);
        
        // Change color when time is running out
        if (minutes < 5 && hours == 0) {
            timerLabel.setForeground(DANGER_COLOR);
            timerLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        } else if (minutes < 10 && hours == 0) {
            timerLabel.setForeground(WARNING_COLOR);
            timerLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        } else {
            timerLabel.setForeground(PRIMARY_COLOR);
            timerLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        }
    }
    
    private void autoSubmit() {
        saveCurrentAnswer();
        timer.stop();
        JOptionPane.showMessageDialog(this, 
            "Time is up! Your exam has been submitted automatically.", 
            "Time Expired", JOptionPane.INFORMATION_MESSAGE);
        submitExam();
    }
    
    private void submitExam() {
        saveCurrentAnswer();
        timer.stop();
        
        // Calculate score
        int correct = 0;
        int total = questions.size();
        int answered = 0;
        
        for (Question question : questions) {
            String userAnswer = examSession.getAnswer(question.getId());
            if (userAnswer != null) {
                answered++;
                if (userAnswer.equals(question.getCorrectAnswer())) {
                    correct++;
                }
            }
        }
        
        double percentage = (correct * 100.0) / total;
        
        // Show enhanced results
        showResults(total, correct, answered, percentage);
        
        dispose();
    }
    
    private void showResults(int total, int correct, int answered, double percentage) {
        ResultsFrame resultsFrame = new ResultsFrame(total, correct, answered, percentage);
        resultsFrame.setVisible(true);
    }
    
    private void closeExam() {
        saveCurrentAnswer();
        if (timer != null) {
            timer.stop();
        }
        dispose();
    }
}
