-- =====================================================
-- ERP-Based Integrated Student Management System
-- MySQL Database Schema
-- =====================================================

-- Create Database
CREATE DATABASE IF NOT EXISTS university_erp;
USE university_erp;

-- =====================================================
-- 1. ROLES TABLE
-- =====================================================
CREATE TABLE IF NOT EXISTS roles (
    role_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    role_name VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- =====================================================
-- 2. USERS TABLE (Authentication)
-- =====================================================
CREATE TABLE IF NOT EXISTS users (
    user_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role_id BIGINT NOT NULL,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (role_id) REFERENCES roles(role_id) ON DELETE RESTRICT
);

-- Indexes for users table
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_users_role ON users(role_id);

-- =====================================================
-- 3. DEPARTMENTS TABLE
-- =====================================================
CREATE TABLE IF NOT EXISTS departments (
    department_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    department_name VARCHAR(100) NOT NULL UNIQUE,
    department_code VARCHAR(20) NOT NULL UNIQUE,
    description VARCHAR(500),
    head_of_department VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE INDEX idx_dept_code ON departments(department_code);

-- =====================================================
-- 4. STUDENTS TABLE
-- =====================================================
CREATE TABLE IF NOT EXISTS students (
    student_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL UNIQUE,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    date_of_birth DATE NOT NULL,
    gender VARCHAR(10),
    phone_number VARCHAR(20),
    address VARCHAR(255),
    department_id BIGINT NOT NULL,
    admission_date DATE NOT NULL,
    enrollment_number VARCHAR(50) UNIQUE,
    profile_image VARCHAR(255),
    blood_group VARCHAR(5),
    emergency_contact VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (department_id) REFERENCES departments(department_id) ON DELETE RESTRICT
);

CREATE INDEX idx_student_enrollment ON students(enrollment_number);
CREATE INDEX idx_student_dept ON students(department_id);

-- =====================================================
-- 5. FACULTY TABLE
-- =====================================================
CREATE TABLE IF NOT EXISTS faculty (
    faculty_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL UNIQUE,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    date_of_birth DATE NOT NULL,
    gender VARCHAR(10),
    phone_number VARCHAR(20),
    address VARCHAR(255),
    department_id BIGINT NOT NULL,
    designation VARCHAR(50),
    qualification VARCHAR(100),
    experience_years INT,
    date_of_joining DATE NOT NULL,
    employee_id VARCHAR(50) UNIQUE,
    profile_image VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (department_id) REFERENCES departments(department_id) ON DELETE RESTRICT
);

CREATE INDEX idx_faculty_emp_id ON faculty(employee_id);
CREATE INDEX idx_faculty_dept ON faculty(department_id);

-- =====================================================
-- 6. COURSES TABLE
-- =====================================================
CREATE TABLE IF NOT EXISTS courses (
    course_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    course_name VARCHAR(100) NOT NULL,
    course_code VARCHAR(20) NOT NULL UNIQUE,
    department_id BIGINT NOT NULL,
    credits INT NOT NULL,
    description VARCHAR(500),
    semester INT NOT NULL,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (department_id) REFERENCES departments(department_id) ON DELETE RESTRICT
);

CREATE INDEX idx_course_code ON courses(course_code);
CREATE INDEX idx_course_dept ON courses(department_id);

-- =====================================================
-- 7. COURSE_ASSIGNMENTS TABLE (Faculty to Courses)
-- =====================================================
CREATE TABLE IF NOT EXISTS course_assignments (
    assignment_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    course_id BIGINT NOT NULL,
    faculty_id BIGINT NOT NULL,
    academic_year VARCHAR(20) NOT NULL,
    semester INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (course_id) REFERENCES courses(course_id) ON DELETE CASCADE,
    FOREIGN KEY (faculty_id) REFERENCES faculty(faculty_id) ON DELETE CASCADE,
    UNIQUE KEY unique_assignment (course_id, academic_year, semester)
);

CREATE INDEX idx_assignment_course ON course_assignments(course_id);
CREATE INDEX idx_assignment_faculty ON course_assignments(faculty_id);

-- =====================================================
-- 8. ENROLLMENTS TABLE (Student Course Enrollment)
-- =====================================================
CREATE TABLE IF NOT EXISTS enrollments (
    enrollment_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    student_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    academic_year VARCHAR(20) NOT NULL,
    semester INT NOT NULL,
    enrollment_date DATE NOT NULL,
    status ENUM('ACTIVE', 'DROPPED', 'COMPLETED') DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES courses(course_id) ON DELETE CASCADE,
    UNIQUE KEY unique_enrollment (student_id, course_id, academic_year, semester)
);

CREATE INDEX idx_enrollment_student ON enrollments(student_id);
CREATE INDEX idx_enrollment_course ON enrollments(course_id);

-- =====================================================
-- 9. ATTENDANCE TABLE
-- =====================================================
CREATE TABLE IF NOT EXISTS attendance (
    attendance_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    student_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    faculty_id BIGINT NOT NULL,
    attendance_date DATE NOT NULL,
    status ENUM('PRESENT', 'ABSENT', 'LEAVE') DEFAULT 'PRESENT',
    academic_year VARCHAR(20) NOT NULL,
    semester INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES courses(course_id) ON DELETE CASCADE,
    FOREIGN KEY (faculty_id) REFERENCES faculty(faculty_id) ON DELETE CASCADE,
    UNIQUE KEY unique_attendance (student_id, course_id, attendance_date)
);

CREATE INDEX idx_attendance_student ON attendance(student_id);
CREATE INDEX idx_attendance_course ON attendance(course_id);
CREATE INDEX idx_attendance_date ON attendance(attendance_date);

-- =====================================================
-- 10. EXAMS TABLE
-- =====================================================
CREATE TABLE IF NOT EXISTS exams (
    exam_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    exam_name VARCHAR(100) NOT NULL,
    course_id BIGINT NOT NULL,
    exam_date DATE NOT NULL,
    exam_time TIME NOT NULL,
    duration_minutes INT NOT NULL,
    total_marks INT NOT NULL,
    academic_year VARCHAR(20) NOT NULL,
    semester INT NOT NULL,
    exam_type ENUM('MIDTERM', 'FINAL', 'QUIZ', 'ASSIGNMENT') DEFAULT 'MIDTERM',
    is_published BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (course_id) REFERENCES courses(course_id) ON DELETE CASCADE
);

CREATE INDEX idx_exam_course ON exams(course_id);
CREATE INDEX idx_exam_date ON exams(exam_date);

-- =====================================================
-- 11. RESULTS TABLE
-- =====================================================
CREATE TABLE IF NOT EXISTS results (
    result_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    student_id BIGINT NOT NULL,
    exam_id BIGINT NOT NULL,
    marks_obtained DECIMAL(10,2) NOT NULL,
    grade VARCHAR(5),
    remarks VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    FOREIGN KEY (exam_id) REFERENCES exams(exam_id) ON DELETE CASCADE,
    UNIQUE KEY unique_result (student_id, exam_id)
);

CREATE INDEX idx_result_student ON results(student_id);
CREATE INDEX idx_result_exam ON results(exam_id);

-- =====================================================
-- 12. FEE_STRUCTURES TABLE
-- =====================================================
CREATE TABLE IF NOT EXISTS fee_structures (
    fee_structure_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    department_id BIGINT NOT NULL,
    academic_year VARCHAR(20) NOT NULL,
    semester INT NOT NULL,
    tuition_fee DECIMAL(12,2) NOT NULL,
    exam_fee DECIMAL(10,2) DEFAULT 0,
    library_fee DECIMAL(10,2) DEFAULT 0,
    lab_fee DECIMAL(10,2) DEFAULT 0,
    transport_fee DECIMAL(10,2) DEFAULT 0,
    hostel_fee DECIMAL(10,2) DEFAULT 0,
    other_fee DECIMAL(10,2) DEFAULT 0,
    total_fee DECIMAL(12,2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (department_id) REFERENCES departments(department_id) ON DELETE CASCADE,
    UNIQUE KEY unique_fee_structure (department_id, academic_year, semester)
);

-- =====================================================
-- 13. FEE_PAYMENTS TABLE
-- =====================================================
CREATE TABLE IF NOT EXISTS fee_payments (
    payment_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    student_id BIGINT NOT NULL,
    fee_structure_id BIGINT NOT NULL,
    payment_date DATE NOT NULL,
    amount_paid DECIMAL(12,2) NOT NULL,
    payment_mode ENUM('CASH', 'CARD', 'ONLINE', 'CHEQUE', 'DD') DEFAULT 'CASH',
    transaction_id VARCHAR(100),
    receipt_number VARCHAR(50) UNIQUE,
    status ENUM('PENDING', 'COMPLETED', 'FAILED', 'REFUNDED') DEFAULT 'PENDING',
    remarks VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    FOREIGN KEY (fee_structure_id) REFERENCES fee_structures(fee_structure_id) ON DELETE RESTRICT
);

CREATE INDEX idx_payment_student ON fee_payments(student_id);
CREATE INDEX idx_payment_receipt ON fee_payments(receipt_number);

-- =====================================================
-- 14. NOTIFICATIONS TABLE
-- =====================================================
CREATE TABLE IF NOT EXISTS notifications (
    notification_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL,
    message TEXT NOT NULL,
    sender_id BIGINT NOT NULL,
    target_role_id BIGINT,
    target_department_id BIGINT,
    target_student_id BIGINT,
    target_faculty_id BIGINT,
    priority ENUM('LOW', 'MEDIUM', 'HIGH', 'URGENT') DEFAULT 'MEDIUM',
    is_read BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    expires_at TIMESTAMP NULL,
    FOREIGN KEY (sender_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (target_role_id) REFERENCES roles(role_id) ON DELETE SET NULL,
    FOREIGN KEY (target_department_id) REFERENCES departments(department_id) ON DELETE SET NULL,
    FOREIGN KEY (target_student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    FOREIGN KEY (target_faculty_id) REFERENCES faculty(faculty_id) ON DELETE CASCADE
);

CREATE INDEX idx_notification_sender ON notifications(sender_id);
CREATE INDEX idx_notification_target ON notifications(target_role_id);
CREATE INDEX idx_notification_created ON notifications(created_at);

-- =====================================================
-- 15. STUDENT_DOCUMENTS TABLE
-- =====================================================
CREATE TABLE IF NOT EXISTS student_documents (
    document_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    student_id BIGINT NOT NULL,
    document_type VARCHAR(50) NOT NULL,
    document_name VARCHAR(100) NOT NULL,
    file_path VARCHAR(255) NOT NULL,
    file_size BIGINT,
    uploaded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE
);

CREATE INDEX idx_doc_student ON student_documents(student_id);

-- =====================================================
-- 16. ADMIN PROFILE TABLE
-- =====================================================
CREATE TABLE IF NOT EXISTS admin_profiles (
    admin_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL UNIQUE,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    phone_number VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- =====================================================
-- SAMPLE DATA INSERTION
-- =====================================================

-- Insert Roles
INSERT INTO roles (role_name, description) VALUES 
('ADMIN', 'System Administrator with full access'),
('FACULTY', 'Teaching staff with course management access'),
('STUDENT', 'Student with self-service portal access');

-- Insert Departments
INSERT INTO departments (department_name, department_code, description, head_of_department) VALUES 
('Computer Science & Engineering', 'CSE', 'Department of Computer Science and Engineering', 'Dr. John Smith'),
('Electrical Engineering', 'EE', 'Department of Electrical Engineering', 'Dr. Sarah Johnson'),
('Mechanical Engineering', 'ME', 'Department of Mechanical Engineering', 'Dr. Robert Williams'),
('Civil Engineering', 'CE', 'Department of Civil Engineering', 'Dr. Emily Brown'),
('Business Administration', 'BA', 'Department of Business Administration', 'Dr. Michael Davis');

-- Note: User passwords will be encrypted in the application
-- Default passwords for testing: admin123, faculty123, student123 (BCrypt encoded)

-- Sample Admin User
INSERT INTO users (email, password, role_id, is_active) VALUES 
('admin@university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 1, true);

-- Sample Admin Profile
INSERT INTO admin_profiles (user_id, first_name, last_name, phone_number) VALUES 
(1, 'System', 'Administrator', '+91-9876543210');

-- Sample Faculty Users (password: faculty123)
INSERT INTO users (email, password, role_id, is_active) VALUES 
('john.smith@university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 2, true),
('sarah.johnson@university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 2, true);

-- Sample Faculty
INSERT INTO faculty (user_id, first_name, last_name, date_of_birth, gender, phone_number, address, department_id, designation, qualification, experience_years, date_of_joining, employee_id) VALUES 
(2, 'John', 'Smith', '1980-05-15', 'Male', '+91-9876543211', '123 Faculty Colony', 1, 'Professor', 'Ph.D. in Computer Science', 15, '2010-08-01', 'FAC001'),
(3, 'Sarah', 'Johnson', '1985-08-20', 'Female', '+91-9876543212', '456 Faculty Avenue', 1, 'Associate Professor', 'Ph.D. in Data Science', 10, '2015-01-15', 'FAC002');

-- Sample Student Users (password: student123)
INSERT INTO users (email, password, role_id, is_active) VALUES 
('student1@university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 3, true),
('student2@university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 3, true),
('student3@university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 3, true);

-- Sample Students
INSERT INTO students (user_id, first_name, last_name, date_of_birth, gender, phone_number, address, department_id, admission_date, enrollment_number) VALUES 
(4, 'Alice', 'Johnson', '2002-03-15', 'Female', '+91-9876543111', '123 Student Hostel', 1, '2023-08-01', 'ENR2023001'),
(5, 'Bob', 'Williams', '2002-07-22', 'Male', '+91-9876543112', '456 Student PG', 1, '2023-08-01', 'ENR2023002'),
(6, 'Charlie', 'Brown', '2002-11-30', 'Male', '+91-9876543113', '789 Day Scholar', 1, '2023-08-01', 'ENR2023003');

-- Sample Courses
INSERT INTO courses (course_name, course_code, department_id, credits, description, semester) VALUES 
('Data Structures', 'CS201', 1, 4, 'Fundamentals of Data Structures and Algorithms', 3),
('Database Management Systems', 'CS301', 1, 4, 'Introduction to DBMS and SQL', 5),
('Machine Learning', 'CS401', 1, 3, 'Introduction to Machine Learning Algorithms', 7),
('Computer Networks', 'CS302', 1, 3, 'OSI Model and Network Protocols', 5),
('Operating Systems', 'CS202', 1, 4, 'Process Management and Memory Management', 4);

-- Course Assignments
INSERT INTO course_assignments (course_id, faculty_id, academic_year, semester) VALUES 
(1, 1, '2023-2024', 3),
(2, 1, '2023-2024', 5),
(3, 2, '2023-2024', 7);

-- Enrollments
INSERT INTO enrollments (student_id, course_id, academic_year, semester, enrollment_date) VALUES 
(1, 1, '2023-2024', 3, '2023-08-15'),
(1, 2, '2023-2024', 5, '2023-08-15'),
(2, 1, '2023-2024', 3, '2023-08-15'),
(2, 3, '2023-2024', 7, '2023-08-15'),
(3, 1, '2023-2024', 3, '2023-08-15');

-- Fee Structures
INSERT INTO fee_structures (department_id, academic_year, semester, tuition_fee, exam_fee, library_fee, lab_fee, transport_fee, hostel_fee, other_fee, total_fee) VALUES 
(1, '2023-2024', 1, 75000, 5000, 2000, 5000, 10000, 25000, 3000, 125000),
(1, '2023-2024', 2, 75000, 5000, 2000, 5000, 10000, 25000, 3000, 125000);

-- Fee Payments
INSERT INTO fee_payments (student_id, fee_structure_id, payment_date, amount_paid, payment_mode, transaction_id, receipt_number, status) VALUES 
(1, 1, '2023-08-10', 125000, 'ONLINE', 'TXN20230810001', 'RCP001', 'COMPLETED'),
(2, 1, '2023-08-12', 125000, 'CASH', NULL, 'RCP002', 'COMPLETED');

-- Sample Notifications
INSERT INTO notifications (title, message, sender_id, target_role_id, priority) VALUES 
('Welcome to University ERP', 'Welcome to the University ERP System. Please login to access your dashboard.', 1, 3, 'HIGH'),
('Semester Registration Open', 'Semester 2 registration is now open. Please complete your course enrollment.', 1, 3, 'URGENT'),
('Exam Schedule Released', 'Mid-term exam schedule has been released. Check your dashboard for details.', 1, 3, 'HIGH');

-- Sample Exams
INSERT INTO exams (exam_name, course_id, exam_date, exam_time, duration_minutes, total_marks, academic_year, semester, exam_type, is_published) VALUES 
('Data Structures Midterm', 1, '2023-11-15', '09:00:00', 180, 100, '2023-2024', 3, 'MIDTERM', true),
('DBMS Final Exam', 2, '2023-12-10', '09:00:00', 180, 100, '2023-2024', 5, 'FINAL', true);

-- Sample Results
INSERT INTO results (student_id, exam_id, marks_obtained, grade, remarks) VALUES 
(1, 1, 85, 'A', 'Excellent performance'),
(2, 1, 72, 'B+', 'Good performance'),
(1, 2, 90, 'A+', 'Outstanding');

-- Sample Attendance
INSERT INTO attendance (student_id, course_id, faculty_id, attendance_date, status, academic_year, semester) VALUES 
(1, 1, 1, '2023-09-01', 'PRESENT', '2023-2024', 3),
(1, 1, 1, '2023-09-02', 'PRESENT', '2023-2024', 3),
(1, 1, 1, '2023-09-03', 'ABSENT', '2023-2024', 3),
(2, 1, 1, '2023-09-01', 'PRESENT', '2023-2024', 3),
(2, 1, 1, '2023-09-02', 'LEAVE', '2023-2024', 3);

-- =====================================================
-- VIEW: Student Dashboard View
-- =====================================================
CREATE OR REPLACE VIEW v_student_dashboard AS
SELECT 
    s.student_id,
    s.enrollment_number,
    s.first_name,
    s.last_name,
    s.email,
    d.department_name,
    COUNT(DISTINCT e.enrollment_id) as enrolled_courses,
    COUNT(DISTINCT CASE WHEN a.status = 'PRESENT' THEN a.attendance_id END) as present_days,
    COUNT(DISTINCT a.attendance_id) as total_days,
    ROUND(COUNT(DISTINCT CASE WHEN a.status = 'PRESENT' THEN a.attendance_id END) * 100.0 / NULLIF(COUNT(DISTINCT a.attendance_id), 0), 2) as attendance_percentage
FROM students s
JOIN users u ON s.user_id = u.user_id
JOIN departments d ON s.department_id = d.department_id
LEFT JOIN enrollments e ON s.student_id = e.student_id AND e.status = 'ACTIVE'
LEFT JOIN attendance a ON s.student_id = a.student_id
WHERE u.is_active = TRUE
GROUP BY s.student_id, s.enrollment_number, s.first_name, s.last_name, u.email, d.department_name;

-- =====================================================
-- VIEW: Faculty Dashboard View
-- =====================================================
CREATE OR REPLACE VIEW v_faculty_dashboard AS
SELECT 
    f.faculty_id,
    f.employee_id,
    f.first_name,
    f.last_name,
    d.department_name,
    COUNT(DISTINCT ca.assignment_id) as assigned_courses,
    COUNT(DISTINCT e.exam_id) as created_exams,
    COUNT(DISTINCT a.attendance_id) as marked_attendance
FROM faculty f
JOIN users u ON f.user_id = u.user_id
JOIN departments d ON f.department_id = d.department_id
LEFT JOIN course_assignments ca ON f.faculty_id = ca.faculty_id
LEFT JOIN exams e ON ca.course_id = e.course_id
LEFT JOIN attendance a ON f.faculty_id = a.faculty_id
WHERE u.is_active = TRUE
GROUP BY f.faculty_id, f.employee_id, f.first_name, f.last_name, d.department_name;

-- =====================================================
-- VIEW: Fee Status View
-- =====================================================
CREATE OR REPLACE VIEW v_fee_status AS
SELECT 
    s.student_id,
    s.enrollment_number,
    s.first_name,
    s.last_name,
    d.department_name,
    fs.total_fee as total_fee,
    COALESCE(SUM(fp.amount_paid), 0) as total_paid,
    (fs.total_fee - COALESCE(SUM(fp.amount_paid), 0)) as pending_amount,
    CASE 
        WHEN (fs.total_fee - COALESCE(SUM(fp.amount_paid), 0)) <= 0 THEN 'PAID'
        WHEN (fs.total_fee - COALESCE(SUM(fp.amount_paid), 0)) > 0 THEN 'PENDING'
    END as fee_status
FROM students s
JOIN departments d ON s.department_id = d.department_id
JOIN fee_structures fs ON d.department_id = fs.department_id
LEFT JOIN fee_payments fp ON s.student_id = fp.student_id AND fp.status = 'COMPLETED'
GROUP BY s.student_id, s.enrollment_number, s.first_name, s.last_name, d.department_name, fs.total_fee;

-- End of Schema

