CREATE DATABASE IF NOT EXISTS student_results CHARACTER SET utf8mb4;
USE student_results;
CREATE TABLE IF NOT EXISTS students (
    student_id VARCHAR(12) PRIMARY KEY,
    student_name VARCHAR(30) NOT NULL,
    english INT NOT NULL CHECK (english BETWEEN 0 AND 100),
    mathematics INT NOT NULL CHECK (mathematics BETWEEN 0 AND 100),
    science INT NOT NULL CHECK (science BETWEEN 0 AND 100)
);
