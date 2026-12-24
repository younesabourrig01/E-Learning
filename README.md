# Educational Management Platform (Microservices Architecture)

Backend application built with **Spring Boot**, split into **4 independent microservices** following the *database-per-service* pattern with sqlite, combining **synchronous (OpenFeign)** and **asynchronous (RabbitMQ via Docker)** communication.

---

## Data Model (Core Entities)

- **`User`** (`user-service`): `id`, `fullName`, `email`, `role` (`STUDENT`, `TEACHER`, `ADMIN`)
- **`Course`** (`course-service`): `id`, `title`, `description`, `teacherId`
- **`Enrollment`** (`enrollment-service`): `id`, `studentId`, `courseId`, `enrolledAt`
- **`Announcement`** (`announcement-service`): `id`, `title`, `message`, `adminId`, `createdAt`

---

## Actors & Features

- **Student (`STUDENT`)**: view courses, enroll / unenroll from a course, view announcements.
- **Teacher (`TEACHER`)**: manage their own courses, view enrolled students, view announcements.
- **Administrator (`ADMIN`)**: manage announcements (publish, view, delete) triggering asynchronous broadcasting via RabbitMQ.

---

## Standard Microservice Structure (e.g., `announcement-service`)

```text
com.example.announcement
├── client/        # OpenFeign clients (e.g., UserFeignClient)
├── config/        # Spring configurations (e.g., RabbitMQConfig)
├── controller/    # REST endpoints
├── dto/           # Data transfer objects & validation (@Valid, @NotBlank)
├── exception/     # Custom exceptions & global handler (400, 404, FeignException)
├── messaging/     # RabbitMQ producer (AnnProducer)
├── model/         # JPA entities & remote models
├── repository/    # JpaRepository interfaces
├── service/       # Business logic
└── AnnouncementApplication.java  # @SpringBootApplication + @EnableFeignClients
```
---
This mini project created for education educational purposes.
