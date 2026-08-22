# Online Examination System

A comprehensive Java-based Online Examination System built with Swing GUI and SQLite database. This application provides a complete solution for conducting MCQ-based online examinations with user authentication, profile management, timer functionality, and automatic submission.

## Features

### ✅ Login System
- Secure user authentication
- Default credentials provided for testing
- User session management

### ✅ Profile Management
- Update user profile (Full Name, Email)
- Change password with validation
- Password confirmation requirement

### ✅ MCQ Examination
- Multiple Choice Questions (MCQs) interface
- Navigate between questions (Previous/Next)
- Clear selection option
- Save answers automatically
- Visual question counter

### ✅ Timer and Auto Submit
- Real-time countdown timer
- 30-minute exam duration (configurable)
- Automatic submission when time expires
- Visual timer display with color coding (red when time is running out)

### ✅ Session Management
- Save exam progress
- Close session with confirmation
- Secure logout functionality

## Technology Stack

- **Java 11+** - Core programming language
- **Java Swing** - GUI framework
- **SQLite** - Embedded database
- **JDBC** - Database connectivity
- **Maven** - Build and dependency management

## Project Structure

```
Online Examination/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── examination/
│                   ├── OnlineExaminationSystem.java  # Main entry point
│                   ├── model/
│                   │   ├── User.java                 # User model
│                   │   ├── Question.java             # Question model
│                   │   └── ExamSession.java          # Exam session model
│                   ├── database/
│                   │   └── DatabaseManager.java      # Database operations
│                   └── gui/
│                       ├── LoginFrame.java           # Login window
│                       ├── MainFrame.java            # Main dashboard
│                       ├── ProfileFrame.java         # Profile management
│                       └── ExamFrame.java            # Exam interface
├── pom.xml                                          # Maven configuration
└── README.md                                        # Project documentation
```

## Prerequisites

- Java JDK 11 or higher
- Maven 3.6 or higher (for building with Maven)
- SQLite JDBC Driver (included via Maven)

## Installation

1. **Clone or download the project**
   ```bash
   cd "Online Examination"
   ```

2. **Build the project using Maven**
   ```bash
   mvn clean package
   ```

3. **Run the application**
   ```bash
   java -cp target/online-examination-system-1.0.0.jar com.examination.OnlineExaminationSystem
   ```
   
   Or if using the shaded JAR:
   ```bash
   java -jar target/online-examination-system-1.0.0.jar
   ```

## Default Credentials

The system comes with two default user accounts for testing:

### Administrator Account
- **Username:** `admin`
- **Password:** `admin123`
- **Full Name:** Administrator
- **Email:** admin@example.com

### Student Account
- **Username:** `student`
- **Password:** `student