CREATE DATABASE student_management_system;
USE student_management_system;

CREATE TABLE students(
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    age INT,
    department VARCHAR(255)
);
SELECT * FROM students;