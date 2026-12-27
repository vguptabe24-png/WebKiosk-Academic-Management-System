-- Run this entire file in MySQL Workbench (or mysql CLI) before starting the app.

CREATE DATABASE IF NOT EXISTS webkiosk_db;
USE webkiosk_db;

CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    roll_no VARCHAR(30) NOT NULL UNIQUE,
    course VARCHAR(50),
    semester VARCHAR(10),
    password VARCHAR(50) NOT NULL
);

CREATE TABLE admin (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(50) NOT NULL
);

CREATE TABLE attendance (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    subject VARCHAR(50) NOT NULL,
    present_count INT DEFAULT 0,
    total_count INT DEFAULT 0,
    FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE
);

CREATE TABLE marks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    subject VARCHAR(50) NOT NULL,
    exam_type VARCHAR(30) NOT NULL,
    marks_obtained INT NOT NULL,
    max_marks INT NOT NULL,
    FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE
);

CREATE TABLE notices (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    content TEXT NOT NULL,
    posted_date DATE NOT NULL
);

CREATE TABLE timetable (
    id INT AUTO_INCREMENT PRIMARY KEY,
    course VARCHAR(50) NOT NULL,
    semester VARCHAR(10) NOT NULL,
    day VARCHAR(10) NOT NULL,
    period INT NOT NULL,
    subject VARCHAR(50) NOT NULL
);

-- Sample data so you have something to log in with and demo immediately

INSERT INTO admin (username, password) VALUES ('admin', 'admin123');

INSERT INTO students (name, roll_no, course, semester, password) VALUES
('Rahul Sharma', 'CS101', 'B.Tech CSE', '5', 'student123'),
('Priya Singh', 'CS102', 'B.Tech CSE', '5', 'student123');

INSERT INTO timetable (course, semester, day, period, subject) VALUES
('B.Tech CSE', '5', 'Mon', 1, 'Data Structures'),
('B.Tech CSE', '5', 'Mon', 2, 'DBMS'),
('B.Tech CSE', '5', 'Tue', 1, 'Operating Systems'),
('B.Tech CSE', '5', 'Tue', 2, 'Computer Networks'),
('B.Tech CSE', '5', 'Wed', 1, 'Software Engineering');

INSERT INTO notices (title, content, posted_date) VALUES
('Welcome', 'Welcome to the new semester. Check your timetable below.', CURDATE());
