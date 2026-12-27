# Campus Placement Management System

A Java 17 + Spring Boot + MySQL full-stack final-year project.

## Features
- Student registration and login
- Role-based access: ADMIN, STUDENT, RECRUITER
- Student job browsing and applications
- CGPA and deadline eligibility checks
- Recruiter job posting and applicant status updates
- Admin dashboard and user directory
- BCrypt password hashing

## Requirements
- JDK 17+
- Maven 3.8+
- MySQL 8+
- IntelliJ IDEA / Eclipse / VS Code (Java extensions)

## Setup
1. Install and start MySQL.
2. Open `src/main/resources/application.properties`.
3. Set `spring.datasource.username` and `spring.datasource.password` to your local MySQL credentials.
4. In MySQL, run `database/schema.sql` (or allow `createDatabaseIfNotExist=true` to create the database).
5. From the project root, run: `mvn spring-boot:run`
6. Open `http://localhost:8080`.

## Demo accounts
- Admin: `admin@campus.com` / `Admin@123`
- Student: `student@campus.com` / `Student@123`
- Recruiter: `recruiter@campus.com` / `Recruiter@123`

Demo accounts are created automatically on first startup. Change these credentials before any real deployment.

## Student flow
Register a student account -> login -> browse jobs -> apply -> track status.

## Recruiter flow
Login as recruiter -> Post a job -> review applicants -> update status to SHORTLISTED / REJECTED / SELECTED.

## Admin flow
Login as admin -> view dashboard statistics -> view registered users.

## Database
Hibernate creates `users`, `job`, and `job_applications` tables from the JPA entities. The unique constraint on `(student_id, job_id)` prevents duplicate applications.

## Important notes / production hardening
This is an academic starter implementation. Before production use, add CSRF-aware UI tests, server-side validation for all business rules, recruiter/admin provisioning controls, pagination, audit logging, file upload scanning if resumes are added, email verification, password reset, rate limiting, HTTPS, secrets via environment variables, and database backups. Replace demo credentials and do not expose admin/recruiter self-registration.
