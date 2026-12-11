# University ERP System - API Documentation

## Base URL
```
http://localhost:8080/api
```

## Authentication
All endpoints (except `/auth/login`) require JWT authentication.
Include the token in the Authorization header:
```
Authorization: Bearer <jwt_token>
```

## Authentication Endpoints

### 1. Login
**POST** `/api/auth/login`
```json
Request:
{
  "email": "admin@university.edu",
  "password": "admin123"
}

Response:
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "email": "admin@university.edu",
  "role": "ADMIN",
  "userId": 1
}
```

### 2. Get Current User
**GET** `/api/auth/me`

## Department Endpoints

### 1. Get All Departments
**GET** `/api/departments`

### 2. Get Department by ID
**GET** `/api/departments/{id}`

### 3. Create Department
**POST** `/api/departments`
```json
{
  "departmentName": "Computer Science",
  "departmentCode": "CS",
  "description": "Department of CS",
  "headOfDepartment": "Dr. John"
}
```

## Student Endpoints

### 1. Get All Students
**GET** `/api/students`

### 2. Get Student by ID
**GET** `/api/students/{id}`

### 3. Create Student
**POST** `/api/students`
```json
{
  "email": "student@university.edu",
  "password": "password123",
  "firstName": "John",
  "lastName": "Doe",
  "dateOfBirth": "2002-01-15",
  "gender": "MALE",
  "phoneNumber": "+91-9876543210",
  "address": "123 Main St",
  "departmentId": 1,
  "admissionDate": "2023-08-01",
  "enrollmentNumber": "ENR2023001"
}
```

## Faculty Endpoints

### 1. Get All Faculty
**GET** `/api/faculty`

### 2. Get Faculty by ID
**GET** `/api/faculty/{id}`

### 3. Create Faculty
**POST** `/api/faculty`
```json
{
  "email": "faculty@university.edu",
  "password": "password123",
  "firstName": "Dr. Smith",
  "lastName": "Johnson",
  "dateOfBirth": "1980-05-15",
  "gender": "MALE",
  "phoneNumber": "+91-9876543211",
  "departmentId": 1,
  "designation": "Professor",
  "qualification": "Ph.D.",
  "experienceYears": 15,
  "dateOfJoining": "2010-08-01",
  "employeeId": "FAC001"
}
```

## Course Endpoints

### 1. Get All Courses
**GET** `/api/courses`

### 2. Get Course by ID
**GET** `/api/courses/{id}`

### 3. Create Course
**POST** `/api/courses`
```json
{
  "courseName": "Data Structures",
  "courseCode": "CS201",
  "departmentId": 1,
  "credits": 4,
  "description": "Fundamentals of Data Structures",
  "semester": 3
}
```

### 4. Assign Faculty to Course
**POST** `/api/courses/assign`
```json
{
  "courseId": 1,
  "facultyId": 1,
  "academicYear": "2023-2024",
  "semester": 3
}
```

## Attendance Endpoints

### 1. Mark Attendance
**POST** `/api/attendance/mark`
```json
{
  "studentId": 1,
  "courseId": 1,
  "facultyId": 1,
  "attendanceDate": "2023-09-01",
  "status": "PRESENT",
  "academicYear": "2023-2024",
  "semester": 3
}
```

### 2. Bulk Mark Attendance
**POST** `/api/attendance/mark-bulk`
```json
{
  "courseId": 1,
  "facultyId": 1,
  "attendanceDate": "2023-09-01",
  "academicYear": "2023-2024",
  "semester": 3,
  "attendanceList": [
    { "studentId": 1, "status": "PRESENT" },
    { "studentId": 2, "status": "ABSENT" }
  ]
}
```

### 3. Get Student Attendance
**GET** `/api/attendance/student/{studentId}?academicYear=2023-2024&semester=3`

## Exam Endpoints

### 1. Get All Exams
**GET** `/api/exams`

### 2. Get Exams by Course
**GET** `/api/exams/course/{courseId}`

### 3. Create Exam
**POST** `/api/exams`
```json
{
  "examName": "Midterm Exam",
  "courseId": 1,
  "examDate": "2023-11-15",
  "examTime": "09:00:00",
  "durationMinutes": 180,
  "totalMarks": 100,
  "academicYear": "2023-2024",
  "semester": 3,
  "examType": "MIDTERM"
}
```

## Result Endpoints

### 1. Get Results by Student
**GET** `/api/results/student/{studentId}`

### 2. Create Result
**POST** `/api/results`
```json
{
  "studentId": 1,
  "examId": 1,
  "marksObtained": 85.5,
  "grade": "A",
  "remarks": "Excellent performance"
}
```

## Fee Endpoints

### 1. Get All Fee Structures
**GET** `/api/fees/structure`

### 2. Create Fee Structure
**POST** `/api/fees/structure`
```json
{
  "departmentId": 1,
  "academicYear": "2023-2024",
  "semester": 1,
  "tuitionFee": 75000,
  "examFee": 5000,
  "libraryFee": 2000,
  "labFee": 5000,
  "transportFee": 10000,
  "hostelFee": 25000,
  "otherFee": 3000
}
```

### 3. Record Payment
**POST** `/api/fees/payment`
```json
{
  "studentId": 1,
  "feeStructureId": 1,
  "paymentDate": "2023-08-10",
  "amountPaid": 125000,
  "paymentMode": "ONLINE",
  "transactionId": "TXN123456"
}
```

### 4. Get Fee Status
**GET** `/api/fees/student/{studentId}/status`

## User Roles
- **ADMIN**: Full access to all modules
- **FACULTY**: Can manage courses, attendance, exams, results
- **STUDENT**: Can view courses, attendance, results, fees

## Error Responses
```json
{
  "timestamp": "2023-11-15T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Resource not found"
}
