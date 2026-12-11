# University ERP — Integrated Student Management System

A full-stack university ERP application for managing academic and administrative workflows. The repository contains a Spring Boot backend, a React frontend, a MySQL schema, and API/project documentation.

## Modules documented in the project

- Authentication with JWT and role-based access for Admin, Faculty, and Student users.
- Student and faculty records.
- Departments, courses, and course assignments.
- Student enrollment.
- Individual and bulk attendance management.
- Exam scheduling, marks, grades, and result publication.
- Fee structures, payment records, and fee-status tracking.
- REST API endpoints for the application modules.

## Technology stack

| Layer | Technologies |
|---|---|
| Backend | Java 17, Spring Boot 3.2, Spring Web |
| Persistence | Spring Data JPA / Hibernate |
| Database | MySQL 8 |
| Security | Spring Security, JWT (JJWT) |
| Frontend | React 18, React Router 6, Vite |
| UI | Material UI, Emotion, React Hot Toast |
| Build tools | Maven, npm |

## Repository structure

```text
Student-Management-System/
└── ERP-Based-Integrated-Student-Management-System/
    ├── backend/
    │   ├── pom.xml
    │   └── src/main/
    │       ├── java/com/university/erp/
    │       │   ├── controller/
    │       │   ├── service/
    │       │   ├── repository/
    │       │   ├── entity/
    │       │   ├── dto/
    │       │   ├── security/
    │       │   └── exception/
    │       └── resources/application.properties
    ├── database/schema.sql
    ├── docs/
    │   ├── API.md
    │   └── FOLDER_STRUCTURE.md
    └── frontend/
        ├── package.json
        └── src/
```

## Prerequisites

- Java 17+
- Maven
- Node.js 18+
- MySQL 8+

## Database setup

Create the database and tables using the supplied schema:

```bash
mysql -u root -p < database/schema.sql
```

Run this command from the `ERP-Based-Integrated-Student-Management-System` directory.

## Configure the backend

The committed `application.properties` reads database and JWT settings from environment variables. Set these before starting the backend:

| Variable | Purpose |
|---|---|
| `DB_URL` | MySQL JDBC URL (optional; a local default is configured) |
| `DB_USERNAME` | MySQL username |
| `DB_PASSWORD` | MySQL password |
| `JWT_SECRET` | Private signing secret of at least 256 bits |

Example PowerShell setup (replace the values with your local settings):

```powershell
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = "your-local-mysql-password"
$env:JWT_SECRET = "generate-a-private-random-secret-at-least-32-bytes-long"
```

Do not commit local passwords, JWT secrets, real student information, or production configuration.

## Run the backend

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

The backend is configured for port `8080`.

## Run the frontend

Open a second terminal:

```bash
cd frontend
npm install
npm run dev
```

Use the local URL printed by Vite.

## API documentation

See [docs/API.md](ERP-Based-Integrated-Student-Management-System/docs/API.md) for authentication and module endpoints.

## Security notes

- Configure a unique, private JWT signing secret before running the application.
- Use environment variables for database credentials.
- Do not use sample credentials in production.
- Rotate any credentials that may previously have been exposed in a public commit.
- Use synthetic student data for demonstrations and testing.

## Author

**Karthikeyan K**

[GitHub repository](https://github.com/karthikeyank98547-bit/Student-Management-System)
