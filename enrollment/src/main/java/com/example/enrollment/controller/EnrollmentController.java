package com.example.enrollment.controller;

import com.example.enrollment.dto.EnrollmentRequestDTO;
import com.example.enrollment.dto.EnrollmentResponseDTO;
import com.example.enrollment.service.EnrollmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    //create enr
    @PostMapping
    public ResponseEntity<EnrollmentResponseDTO> createEnrollment(@Valid @RequestBody EnrollmentRequestDTO requestDTO) {
        EnrollmentResponseDTO created = service.createEnrollment(requestDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    //get all enr
    @GetMapping
    public ResponseEntity<List<EnrollmentResponseDTO>> getAllEnrollments() {
        return ResponseEntity.ok(service.getAllEnrollments());
    }

    //get enr by id
    @GetMapping("/{id}")
    public ResponseEntity<EnrollmentResponseDTO> getEnrollmentById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getEnrollmentById(id));
    }

    //get enr by std id
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<EnrollmentResponseDTO>> getEnrollmentsByStudentId(@PathVariable Long studentId) {
        return ResponseEntity.ok(service.getEnrollmentsByStudentId(studentId));
    }

    //get enrs by crs id
    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<EnrollmentResponseDTO>> getEnrollmentsByCourseId(@PathVariable Long courseId) {
        return ResponseEntity.ok(service.getEnrollmentsByCourseId(courseId));
    }

    //delete enr
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEnrollment(@PathVariable Long id) {
        service.deleteEnrollment(id);
        return ResponseEntity.ok("Enrollment cancelled/deleted successfully with ID: " + id);
    }
}
