# University ERP System - API Documentation

## Base URL
```
http://localhost:8080/api
```

## Authentication

All endpoints except `/auth/login` require JWT authentication. Include the token in the Authorization header:

```
Authorization: Bearer <jwt_token>
```

## Authentication Endpoints

### Login
**POST** `/api/auth/login`

Example request (replace with an account configured in your local environment):

```json
{
  "email": "your-email@example.com",
  "password": "your-local-password"
}
```

Example response shape:

```json
{
  "token": "<jwt_token>",
  "email": "your-email@example.com",
  "role": "ADMIN",
  "userId": 1
}
```

### Get Current User
**GET** `/api/auth/me`

## Department Endpoints

- **GET** `/api/departments` — list departments.
- **GET** `/api/departments/{id}` — retrieve a department.
- **POST** `/api/departments` — create a department.

Example body:

```json
{
  "departmentName": "Computer Science",
  "departmentCode": "CS",
  "description": "Department of CS",
  "headOfDepartment": "Department Head"
}
```

## Student Endpoints

- **GET** `/api/students` — list students.
- **GET** `/api/students/{id}` — retrieve a student.
- **POST** `/api/students` — create a student.

Example body:

```json
{
  "email": "student@example.com",
  "password": "replace-with-a-local-password",
  "firstName": "Sample",
  "lastName": "Student",
  "dateOfBirth": "2002-01-15",
  "gender": "MALE",
  "phoneNumber": "+91-9000000000",
  "address": "Sample address",
  "departmentId": 1,
  "admissionDate": "2023-08-01",
  "enrollmentNumber": "ENR2023001"
}
```

## Faculty Endpoints

- **GET** `/api/faculty` — list faculty.
- **GET** `/api/faculty/{id}` — retrieve a faculty member.
- **POST** `/api/faculty` — create a faculty member.

## Course Endpoints

- **GET** `/api/courses` — list courses.
- **GET** `/api/courses/{id}` — retrieve a course.
- **POST** `/api/courses` — create a course.
- **POST** `/api/courses/assign` — assign faculty to a course.

## Attendance Endpoints

- **POST** `/api/attendance/mark` — mark individual attendance.
- **POST** `/api/attendance/mark-bulk` — submit attendance for multiple students.
- **GET** `/api/attendance/student/{studentId}?academicYear=2023-2024&semester=3` — retrieve student attendance.

## Exam Endpoints

- **GET** `/api/exams` — list exams.
- **GET** `/api/exams/course/{courseId}` — list exams for a course.
- **POST** `/api/exams` — create an exam.

## Result Endpoints

- **GET** `/api/results/student/{studentId}` — retrieve a student's results.
- **POST** `/api/results` — create a result.

## Fee Endpoints

- **GET** `/api/fees/structure` — list fee structures.
- **POST** `/api/fees/structure` — create a fee structure.
- **POST** `/api/fees/payment` — record a payment.
- **GET** `/api/fees/student/{studentId}/status` — retrieve fee status.

## User Roles

- **ADMIN**: administrative access.
- **FACULTY**: course, attendance, exam, and result workflows.
- **STUDENT**: student-facing academic and fee information.

## Error Response Shape

```json
{
  "timestamp": "2023-11-15T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Resource not found"
}
```

Use only synthetic data in examples. Do not put real passwords, tokens, or personal student data in API documentation.
