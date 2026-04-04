package com.examination.database;

import com.examination.model.Question;
import com.examination.model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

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
            // Create users table
            String createUsersTable = "CREATE TABLE IF NOT EXISTS users (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "username TEXT UNIQUE NOT NULL, " +
                    "password TEXT NOT NULL, " +
                    "full_name TEXT NOT NULL, " +
                    "email TEXT NOT NULL)";
            
            // Create questions table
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
            
            // Insert sample data if tables are empty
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
            
            // Default admin user
            pstmt.setString(1, "admin");
            pstmt.setString(2, "admin123");
            pstmt.setString(3, "Administrator");
            pstmt.setString(4, "admin@example.com");
            pstmt.executeUpdate();
            
            // Default student user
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
                {"What is the time complexity of binary search?", "O(n)", "O(log n)", "O(n log n)", "O(1)", "B"},
                {"Which data structure follows LIFO principle?", "Queue", "Stack", "Array", "LinkedList", "B"},
                {"What is the default value of boolean in Java?", "true", "false", "0", "null", "B"},
                {"Which keyword is used to inherit a class in Java?", "implements", "extends", "inherits", "super", "B"},
                {"What is the size of int in Java?", "16 bits", "32 bits", "64 bits", "8 bits", "B"},
                {"Which method is used to start a thread in Java?", "run()", "start()", "execute()", "begin()", "B"}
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
    
    public User authenticateUser(String username, String password) throws SQLException {
        try (Connection conn = getConnection()) {
            String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new User(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("full_name"),
                    rs.getString("email")
                );
            }
            return null;
        }
    }
    
    public boolean updateUserProfile(int userId, String fullName, String email) throws SQLException {
        try (Connection conn = getConnection()) {
            String sql = "UPDATE users SET full_name = ?, email = ? WHERE id = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, fullName);
            pstmt.setString(2, email);
            pstmt.setInt(3, userId);
            
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public boolean updatePassword(int userId, String newPassword) throws SQLException {
        try (Connection conn = getConnection()) {
            String sql = "UPDATE users SET password = ? WHERE id = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, newPassword);
            pstmt.setInt(2, userId);
            
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public User getUserById(int userId) throws SQLException {
        try (Connection conn = getConnection()) {
            String sql = "SELECT * FROM users WHERE id = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new User(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("full_name"),
                    rs.getString("email")
                );
            }
            return null;
        }
    }
    
    public List<Question> getAllQuestions() throws SQLException {
        List<Question> questions = new ArrayList<>();
        try (Connection conn = getConnection()) {
            String sql = "SELECT * FROM questions";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                questions.add(new Question(
                    rs.getInt("id"),
                    rs.getString("question_text"),
                    rs.getString("option_a"),
                    rs.getString("option_b"),
                    rs.getString("option_c"),
                    rs.getString("option_d"),
                    rs.getString("correct_answer")
                ));
            }
        }
        return questions;
    }
    
    public Question getQuestionById(int questionId) throws SQLException {
        try (Connection conn = getConnection()) {
            String sql = "SELECT * FROM questions WHERE id = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, questionId);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Question(
                    rs.getInt("id"),
                    rs.getString("question_text"),
                    rs.getString("option_a"),
                    rs.getString("option_b"),
                    rs.getString("option_c"),
                    rs.getString("option_d"),
                    rs.getString("correct_answer")
                );
            }
            return null;
        }
    }
}

