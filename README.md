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
- **Password:** `student123`
- **Full Name:** John Student
- **Email:** student@example.com

## Usage Guide

### 1. Login
- Launch the application
- Enter username and password
- Click "Login" or press Enter

### 2. Update Profile
- Click "Update Profile & Password" from the main menu
- Update your full name and email
- Click "Update Profile" to save changes

### 3. Change Password
- Open the Profile window
- Enter current password
- Enter new password (minimum 6 characters)
- Confirm new password
- Click "Update Password"

### 4. Take Exam
- Click "Start Exam" from the main menu
- Confirm to start the exam
- Select answers for each MCQ
- Use "Previous" and "Next" buttons to navigate
- Use "Clear Selection" to deselect an answer
- Click "Submit Exam" when finished
- Timer will auto-submit when time expires

### 5. Logout
- Click "Logout" from the main menu
- Confirm logout
- You will be returned to the login screen

## Database

The application uses SQLite database (`examination.db`) which is automatically created on first run. The database includes:

- **users table:** Stores user credentials and profile information
- **questions table:** Stores MCQ questions and answers

Sample questions are automatically inserted on first run.

## Exam Configuration

- **Exam Duration:** 30 minutes (configurable in `MainFrame.java`)
- **Total Questions:** 10 (configurable by adding more questions to database)
- **Question Type:** Multiple Choice (A, B, C, D)

## Customization

### Adding Questions
Questions can be added directly to the database or programmatically in `DatabaseManager.java` in the `insertSampleQuestions()` method.

### Changing Exam Duration
Modify the duration parameter in `MainFrame.java` when creating the `ExamFrame`:
```java
ExamFrame examFrame = new ExamFrame(currentUser, 30); // 30 minutes
```

## Build and Run (Alternative - Without Maven)

If you don't have Maven, you can compile and run manually:

1. **Download SQLite JDBC Driver**
   - Download from: https://github.com/xerial/sqlite-jdbc/releases
   - Place `sqlite-jdbc-*.jar` in a `lib` folder

2. **Compile**
   ```bash
   javac -cp "lib/sqlite-jdbc-*.jar" -d out src/main/java/com/examination/**/*.java
   ```

3. **Run**
   ```bash
   java -cp "out:lib/sqlite-jdbc-*.jar" com.examination.OnlineExaminationSystem
   ```

## Features in Detail

### Timer Functionality
- Real-time countdown display
- Updates every second
- Color-coded warnings (red when < 5 minutes remaining)
- Automatic submission on expiry

### Answer Management
- Answers are saved automatically when navigating between questions
- Answers persist during the exam session
- Clear selection option available
- Answers are evaluated on submission

### Session Management
- Exam session tracks all user answers
- Session closes properly on logout or window close
- Confirmation dialogs prevent accidental exits

## Troubleshooting

### Database Issues
- If the database file is corrupted, delete `examination.db` and restart the application
- Ensure write permissions in the application directory

### JDBC Driver Issues
- Ensure SQLite JDBC driver is in the classpath
- Check Maven dependencies are properly downloaded

### GUI Issues
- Ensure Java 11+ is installed
- Check system look and feel compatibility

## Future Enhancements

Potential improvements for future versions:
- Result history and analytics
- Multiple exam types
- Question randomization
- Admin panel for question management
- User registration functionality
- Password encryption
- Network-based examination
- Export results to PDF

## License

This project is provided as-is for educational purposes.

## Author

Online Examination System - Java Project

## Support

For issues or questions, please check the code comments or database schema for guidance.

