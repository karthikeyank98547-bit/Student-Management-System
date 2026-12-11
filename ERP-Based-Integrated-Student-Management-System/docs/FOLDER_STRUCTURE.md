# University ERP System - Project Structure

## Project Overview

```
erp-system/
├── backend/                    # Spring Boot Backend
├── frontend/                   # React Frontend
├── database/                   # Database Scripts
└── docs/                       # Documentation
```

## Backend Structure (Spring Boot)

```
backend/
├── pom.xml                     # Maven dependencies
├── src/
│   └── main/
│       ├── java/com/university/erp/
│       │   ├── ErpApplication.java           # Main application class
│       │   ├── controller/                   # REST Controllers
│       │   ├── service/                      # Business Logic
│       │   ├── repository/                  # Data Access Layer
│       │   ├── entity/                      # JPA Entities
│       │   ├── dto/                         # Data Transfer Objects
│       │   ├── security/                    # Security Configuration
│       │   └── exception/                   # Exception Handling
│       └── resources/
│           └── application.properties         # Application config
```

## Frontend Structure (React)

```
frontend/
├── package.json                # NPM dependencies
├── vite.config.js             # Vite configuration
├── index.html                 # HTML template
└── src/
    ├── main.jsx               # React entry point
    ├── App.jsx                # Main application component
    ├── index.css              # Global styles
    ├── context/               # React Context
    ├── services/              # API services
    ├── components/            # Reusable components
    └── pages/                # Page components
```

## Key Features

### Authentication Module
- JWT-based authentication
- Role-based authorization (ADMIN, FACULTY, STUDENT)
- Secure password hashing with BCrypt

### Student Management
- CRUD operations for students
- Profile management
- Document upload support

### Faculty Management
- CRUD operations for faculty
- Department assignment
- Course assignment

### Course and Department Management
- Department creation and management
- Course creation and assignment
- Faculty-course mapping
- Student course enrollment

### Attendance Management
- Individual and bulk attendance marking
- Attendance reports
- Student attendance tracking

### Examination Module
- Exam scheduling
- Marks entry
- Grade calculation
- Result publication

### Fees Management
- Fee structure setup
- Payment tracking
- Pending fee alerts
- Payment history

## Running the Application

### Prerequisites
- Java 17+
- Node.js 18+
- MySQL 8.0+

### Backend Setup
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

### Frontend Setup
```bash
cd frontend
npm install
npm run dev
```

### Database Setup
```bash
mysql -u root -p < database/schema.sql
```

## Default Credentials
- Admin: admin@university.edu / admin123
- Faculty: john.smith@university.edu / faculty123
- Student: student1@university.edu / student123
