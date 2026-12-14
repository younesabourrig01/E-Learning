package com.example.enrollment.dto;

import java.time.LocalDateTime;

public class EnrollmentResponseDTO {
    private Long id;
    private Long studentId;
    private Long courseId;
    private LocalDateTime dateInscription;

    public EnrollmentResponseDTO() {
    }

    public EnrollmentResponseDTO(Long id, Long studentId, Long courseId, LocalDateTime dateInscription) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.dateInscription = dateInscription;
    }

    // Getters
    public Long getId() {
        return id;
    }
    public Long getStudentId() {
        return studentId;
    }
    public Long getCourseId() {
        return courseId;
    }
    public LocalDateTime getDateInscription() {
        return dateInscription;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }
    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }
    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }
    public void setDateInscription(LocalDateTime dateInscription) {
        this.dateInscription = dateInscription;
    }
}
