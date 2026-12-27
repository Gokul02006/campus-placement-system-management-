# System Diagrams

## 1. Use-case diagram (PlantUML)
```plantuml
@startuml
left to right direction
actor Student
actor Recruiter
actor Admin
rectangle "Campus Placement System" {
 usecase "Register / Login" as U1
 usecase "View Jobs" as U2
 usecase "Apply for Job" as U3
 usecase "Track Application" as U4
 usecase "Post Job" as U5
 usecase "Review Applicants" as U6
 usecase "Update Status" as U7
 usecase "View Dashboard" as U8
 usecase "Manage Users" as U9
}
Student --> U1
Student --> U2
Student --> U3
Student --> U4
Recruiter --> U1
Recruiter --> U5
Recruiter --> U6
Recruiter --> U7
Admin --> U1
Admin --> U8
Admin --> U9
@enduml
```

## 2. ER diagram (Mermaid)
```mermaid
erDiagram
  APP_USER ||--o{ JOB : posts
  APP_USER ||--o{ JOB_APPLICATION : submits
  JOB ||--o{ JOB_APPLICATION : receives
  APP_USER {
    bigint id PK
    string full_name
    string email UK
    string password
    string role
    string department
    decimal cgpa
    string phone
  }
  JOB {
    bigint id PK
    string title
    string company
    string description
    string location
    string package_lpa
    decimal minimum_cgpa
    date deadline
    bigint recruiter_id FK
  }
  JOB_APPLICATION {
    bigint id PK
    bigint student_id FK
    bigint job_id FK
    string status
    datetime applied_at
  }
```

## 3. Activity flow
```mermaid
flowchart TD
 A[Open application] --> B[Login or Register]
 B --> C{Role}
 C -->|Student| D[Browse jobs]
 D --> E[Check CGPA and deadline]
 E --> F{Eligible and not applied?}
 F -->|Yes| G[Submit application]
 F -->|No| H[Show validation message]
 G --> I[Track status]
 C -->|Recruiter| J[Post job / Review applicants]
 J --> K[Update application status]
 C -->|Admin| L[View dashboard and users]
```
