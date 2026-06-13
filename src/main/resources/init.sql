-- =============================================
-- Exam Attendant Application - Database Setup
-- =============================================

-- Tạo database (nếu chưa có)
CREATE DATABASE IF NOT EXISTS exam_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE exam_db;

-- Tạo bảng exams
CREATE TABLE IF NOT EXISTS exams (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(255) NOT NULL UNIQUE,
    description TEXT         NOT NULL,
    duration    INT          NOT NULL CHECK (duration > 0),
    created_at  DATETIME,
    updated_at  DATETIME
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Dữ liệu mẫu (optional - để test)
INSERT INTO exams (name, description, duration, created_at, updated_at)
VALUES
    ('Java Basics',        'Introduction to Java programming language', 60,  NOW(), NOW()),
    ('Spring Framework',   'Spring Boot, MVC, Data JPA fundamentals',  90,  NOW(), NOW()),
    ('Database Design',    'Relational database and SQL fundamentals',  45,  NOW(), NOW());
