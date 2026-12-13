package com.example.enrollment.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull(message = "L'ID de l'etudiant est obligatoire")
    private Long studentId;
    @NotNull(message = "L'ID de course est obligatoire")
    private Long courseId;
    @CreationTimestamp
    private LocalDateTime dateInscription;

    public Enrollment() {
    }

    // --- All-Args Constructor ---
    public Enrollment(Long id, Long studentId, Long courseId) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
    }

    // --- Getters ---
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

    // --- Setters ---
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
