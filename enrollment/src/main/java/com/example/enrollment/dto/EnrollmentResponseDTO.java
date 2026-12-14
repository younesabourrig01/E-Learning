package com.example.enrollment.dto;

import com.example.enrollment.model.Enrollment;

import java.time.LocalDateTime;

public class EnrollmentResponseDTO {
    private Long id;
    private Long studentId;
    private Long courseId;
    private LocalDateTime dateInscription;
    private String studentName;
    private String courseName;

    public EnrollmentResponseDTO() {
    }

    public EnrollmentResponseDTO
            (
                Enrollment enr,
                String studentName,
                String courseName
            )
    {
        this.id = enr.getId();
        this.studentId = enr.getStudentId();
        this.courseId = enr.getCourseId();
        this.dateInscription = enr.getDateInscription();
        this.studentName = studentName;
        this.courseName = courseName;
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
    public String getStudentName() {
        return studentName;
    }
    public String getCourseName() {
        return courseName;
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
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
}
