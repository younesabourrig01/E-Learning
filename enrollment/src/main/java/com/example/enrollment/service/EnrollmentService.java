
package com.example.enrollment.service;

import com.example.enrollment.client.CourseFeignClient;
import com.example.enrollment.client.UserFeignClient;
import com.example.enrollment.dto.EnrollmentRequestDTO;
import com.example.enrollment.dto.EnrollmentResponseDTO;
import com.example.enrollment.exception.BadRequestException;
import com.example.enrollment.exception.DuplicateResourceException;
import com.example.enrollment.exception.ResourceNotFoundException;
import com.example.enrollment.model.Course;
import com.example.enrollment.model.Enrollment;
import com.example.enrollment.model.User;
import com.example.enrollment.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository repo;
    private final UserFeignClient usClient;
    private final CourseFeignClient crsClient;

    public EnrollmentService
            (
                EnrollmentRepository repo,
                UserFeignClient usClient,
                CourseFeignClient crsClient
            )
    {
        this.repo = repo;
        this.usClient = usClient;
        this.crsClient = crsClient;
    }

    // Convert Entity to Response DTO with additional information
    private EnrollmentResponseDTO toResponseDTO(
            Enrollment enr,
            User student,
            Course course) {

        return new EnrollmentResponseDTO(
                enr,
                student.getFirstName(),
                course.getTitre()
        );
    }

    // Retrieve additional information from other microservices
    private EnrollmentResponseDTO toResponseDTO(Enrollment enr) {

        User student = usClient.getUserById(enr.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student doesn't exist with ID: " + enr.getStudentId()
                ));

        Course course = crsClient.getCourseById(enr.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cours introuvable avec l'ID: " + enr.getCourseId()
                ));

        return toResponseDTO(enr, student, course);
    }

    // Convert Request DTO to Entity
    private Enrollment toEntity(EnrollmentRequestDTO dto) {
        Enrollment enrollment = new Enrollment();
        enrollment.setStudentId(dto.getStudentId());
        enrollment.setCourseId(dto.getCourseId());

        return enrollment;
    }

    // Create enrollment
    public EnrollmentResponseDTO createEnrollment(
            EnrollmentRequestDTO requestDTO) {

        User student = usClient.getUserById(requestDTO.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student doesn't exist"
                ));

        if (!"STUDENT".equals(student.getRole())) {
            throw new BadRequestException(
                    "Seuls les étudiants peuvent s'inscrire à un cours."
            );
        }

        Course course = crsClient.getCourseById(requestDTO.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cours introuvable avec l'ID: "
                                + requestDTO.getCourseId()
                ));

        boolean alreadyExists = repo.existsByStudentIdAndCourseId(
                requestDTO.getStudentId(),
                requestDTO.getCourseId()
        );

        if (alreadyExists) {
            throw new DuplicateResourceException(
                    "L'étudiant est déjà inscrit à ce cours."
            );
        }

        Enrollment enrollment = toEntity(requestDTO);
        Enrollment saved = repo.save(enrollment);

        // Already have student and course, no need to call Feign again
        return toResponseDTO(saved, student, course);
    }

    // Get all enrollments
    public List<EnrollmentResponseDTO> getAllEnrollments() {
        return repo.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    // Get enrollment by ID
    public EnrollmentResponseDTO getEnrollmentById(Long id) {
        Enrollment enrollment = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Enrollment introuvable avec l'ID: " + id
                ));

        return toResponseDTO(enrollment);
    }

    // Get enrollments by student ID
    public List<EnrollmentResponseDTO> getEnrollmentsByStudentId(
            Long studentId) {

        return repo.findByStudentId(studentId)
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    // Get enrollments by course ID
    public List<EnrollmentResponseDTO> getEnrollmentsByCourseId(
            Long courseId) {

        return repo.findByCourseId(courseId)
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    // Delete enrollment
    public void deleteEnrollment(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Enrollment introuvable avec l'ID: " + id
            );
        }

        repo.deleteById(id);
    }
}
