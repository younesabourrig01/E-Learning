package com.example.enrollment.service;

import com.example.enrollment.dto.EnrollmentRequestDTO;
import com.example.enrollment.dto.EnrollmentResponseDTO;
import com.example.enrollment.exception.DuplicateResourceException;
import com.example.enrollment.exception.ResourceNotFoundException;
import com.example.enrollment.model.Enrollment;
import com.example.enrollment.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository repo;

    public EnrollmentService(EnrollmentRepository repo) {
        this.repo = repo;
    }

    private EnrollmentResponseDTO toResponseDTO(Enrollment enrollment) {
        return new EnrollmentResponseDTO(
                enrollment.getId(),
                enrollment.getStudentId(),
                enrollment.getCourseId(),
                enrollment.getDateInscription()
        );
    }

    private Enrollment toEntity(EnrollmentRequestDTO dto) {
        Enrollment enrollment = new Enrollment();
        enrollment.setStudentId(dto.getStudentId());
        enrollment.setCourseId(dto.getCourseId());
        return enrollment;
    }

    //create enr
    public EnrollmentResponseDTO createEnrollment(EnrollmentRequestDTO requestDTO) {
        boolean alreadyExists = repo.existsByStudentIdAndCourseId(
                requestDTO.getStudentId(),
                requestDTO.getCourseId()
        );

        if (alreadyExists) {
            throw new DuplicateResourceException("L'étudiant est déjà inscrit à ce cours.");
        }

        Enrollment enrollment = toEntity(requestDTO);
        Enrollment saved = repo.save(enrollment);

        return toResponseDTO(saved);
    }

    //get all enr
    public List<EnrollmentResponseDTO> getAllEnrollments() {
        return repo.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    //get enr by id
    public EnrollmentResponseDTO getEnrollmentById(Long id) {
        Enrollment enrollment = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment introuvable avec l'ID: " + id));
        return toResponseDTO(enrollment);
    }

    //get all enr by std id
    public List<EnrollmentResponseDTO> getEnrollmentsByStudentId(Long studentId) {
        return repo.findByStudentId(studentId)
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    //get all enr by crs id
    public List<EnrollmentResponseDTO> getEnrollmentsByCourseId(Long courseId) {
        return repo.findByCourseId(courseId)
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    //delete enr
    public void deleteEnrollment(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Enrollment introuvable avec l'ID: " + id);
        }
        repo.deleteById(id);
    }
}
