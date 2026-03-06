package com.examination.database;

import java.sql.*;

public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:examination.db";
    private static DatabaseManager instance;
    
    private DatabaseManager() {
        initializeDatabase();
    }
    
    public static synchronized DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }
    
    private void initializeDatabase() {
        try (Connection conn = getConnection()) {
            String createUsersTable = "CREATE TABLE IF NOT EXISTS users (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "username TEXT UNIQUE NOT NULL, " +
                    "password TEXT NOT NULL, " +
                    "full_name TEXT NOT NULL, " +
                    "email TEXT NOT NULL)";
            
            String createQuestionsTable = "CREATE TABLE IF NOT EXISTS questions (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "question_text TEXT NOT NULL, " +
                    "option_a TEXT NOT NULL, " +
                    "option_b TEXT NOT NULL, " +
                    "option_c TEXT NOT NULL, " +
                    "option_d TEXT NOT NULL, " +
                    "correct_answer TEXT NOT NULL)";
            
            Statement stmt = conn.createStatement();
            stmt.execute(createUsersTable);
            stmt.execute(createQuestionsTable);
            
            if (!hasUsers()) {
                insertDefaultUsers();
            }
            if (!hasQuestions()) {
                insertSampleQuestions();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }
    
    private boolean hasUsers() throws SQLException {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM users")) {
            return rs.getInt(1) > 0;
        }
    }
    
    private boolean hasQuestions() throws SQLException {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM questions")) {
            return rs.getInt(1) > 0;
        }
    }
    
    private void insertDefaultUsers() throws SQLException {
        try (Connection conn = getConnection()) {
            String sql = "INSERT INTO users (username, password, full_name, email) VALUES (?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, "admin");
            pstmt.setString(2, "admin123");
            pstmt.setString(3, "Administrator");
            pstmt.setString(4, "admin@example.com");
            pstmt.executeUpdate();
            
            pstmt.setString(1, "student");
            pstmt.setString(2, "student123");
            pstmt.setString(3, "John Student");
            pstmt.setString(4, "student@example.com");
            pstmt.executeUpdate();
        }
    }
    
    private void insertSampleQuestions() throws SQLException {
        try (Connection conn = getConnection()) {
            String sql = "INSERT INTO questions (question_text, option_a, option_b, option_c, option_d, correct_answer) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            String[][] questions = {
                {"What is the capital of France?", "London", "Berlin", "Paris", "Madrid", "C"},
                {"Which programming language is known as 'Write Once, Run Anywhere'?", "Python", "JavaScript", "Java", "C++", "C"},
                {"What does SQL stand for?", "Structured Query Language", "Simple Query Language", "Standard Query Language", "System Query Language", "A"},
                {"Which of the following is not a Java primitive type?", "int", "String", "double", "boolean", "B"},
                {"What is the time complexity of binary search?", "O(n)", "O(log n)", "O(n log n)", "O(1)", "B"}
            };
            
            for (String[] q : questions) {
                pstmt.setString(1, q[0]);
                pstmt.setString(2, q[1]);
                pstmt.setString(3, q[2]);
                pstmt.setString(4, q[3]);
                pstmt.setString(5, q[4]);
                pstmt.setString(6, q[5]);
                pstmt.executeUpdate();
            }
        }
    }
}
