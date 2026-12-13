package com.example.enrollment.dto;

import jakarta.validation.constraints.NotNull;

public class EnrollmentRequestDTO {
    @NotNull(message = "L'ID de l'etudiant est obligatoire")
    private Long studentId;
    @NotNull(message = "L'ID de course est obligatoire")
    private Long courseId;

    public EnrollmentRequestDTO() {
    }

    public EnrollmentRequestDTO(Long studentId, Long courseId) {
        this.studentId = studentId;
        this.courseId = courseId;
    }

    // Getters and Setters
    public Long getStudentId() {
        return studentId;
    }
    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }
    public Long getCourseId() {
        return courseId;
    }
    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }
}















/*
Request DTO (Getters and Setters): Frameworks like Jackson (JSON),
Spring, or ASP.NET deserialize incoming JSON into a mutable object.
They construct an empty object first and call setters (or assign properties)
to populate each field from the request body, while getters let your service
or validation layer read those values.

Response DTO (Getters Only / Read-Only): Your server builds the response after
business logic finishes, often using constructors, builders, or immutable types
(such as Java records or read-only properties). Because the client only reads the
output and external code should not mutate a finished response mid-serialization,
getters (or read-only accessors) are sufficient.
*/