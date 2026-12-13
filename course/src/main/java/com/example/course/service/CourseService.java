package com.example.course.service;

import com.example.course.dto.CourseRequestDTO;
import com.example.course.dto.CourseResponseDTO;
import com.example.course.exception.BadRequestException;
import com.example.course.exception.ResourceNotFoundException;
import com.example.course.model.Course;
import com.example.course.model.User;
import com.example.course.repository.CourseRepository;
import com.example.course.client.UserFeignClient;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class CourseService {

    final CourseRepository repo;
    final UserFeignClient client;

    public CourseService(CourseRepository repo, UserFeignClient client){
        this.repo = repo;
        this.client = client;
    }
    public CourseResponseDTO toCoudResDTO(Course c){
        return new CourseResponseDTO(
                c.getId(),
                c.getTitre(),
                c.getCapacityMax(),
                c.getEnseignantId(),
                c.getDescription()
        );
    }

    //create course
    public CourseResponseDTO createCourse(CourseRequestDTO cource){
        final User enseignant = client.getUserById(cource.getEnseignantId())
                .orElseThrow(() -> new ResourceNotFoundException("Enseignant doesn't exist"));

        if (!"ENSEIGNANT".equals(enseignant.getRole())) {
            throw new BadRequestException("Role not allowed to create course");
        }

        Course c = new Course();

        c.setEnseignantId(cource.getEnseignantId());
        c.setTitre(cource.getTitre());
        c.setDescription(cource.getDescription());
        c.setCapacityMax(cource.getCapacityMax());

        Course course = repo.save(c);

        return toCoudResDTO(course);
    }
    //get all courses
    public List<CourseResponseDTO> getAllCourses(){
        return repo.findAll()
                .stream()
                .map(this::toCoudResDTO)
                .toList();
    }
    //get all courses by ens id
    public List<CourseResponseDTO> getAllCouByEnsId(Long enseignantId){
        final User ens = client.getUserById(enseignantId)
                .orElseThrow(() -> new ResourceNotFoundException("Enseignant doesn't exist"));

        return repo.findByEnseignantId(ens.getId())
                .stream()
                .map(this::toCoudResDTO)
                .toList();
    }
    //update course
    public CourseResponseDTO updateCourse(CourseRequestDTO courseRequest, Long id, Long enseignantId) {
        Course existingCourse = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with ID: " + id));

        User ens = client.getUserById(enseignantId)
                .orElseThrow(() -> new ResourceNotFoundException("Enseignant not found with ID: " + enseignantId));

        if (!Objects.equals(existingCourse.getEnseignantId(), ens.getId())) {
            throw new BadRequestException("You are not authorized to update this course.");
        }

        if (!"ENSEIGNANT".equals(ens.getRole())) {
            throw new BadRequestException("Only teachers can update courses.");
        }

        existingCourse.setCapacityMax(courseRequest.getCapacityMax());
        existingCourse.setDescription(courseRequest.getDescription());
        existingCourse.setTitre(courseRequest.getTitre());

        Course updatedCourse = repo.save(existingCourse);
        return toCoudResDTO(updatedCourse);
    }
    //get course by id
    public CourseResponseDTO getCrsById(Long id){
        Course crs = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with ID: " + id));
        return toCoudResDTO(crs);
    }
    //delete course
    public String deleteCourse(Long id, Long enseignantId) {
        Course course = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with ID: " + id));

        User ens = client.getUserById(enseignantId)
                .orElseThrow(() -> new ResourceNotFoundException("Enseignant not found with ID: " + enseignantId));

        if (!Objects.equals(course.getEnseignantId(), ens.getId())) {
            throw new BadRequestException("You are not authorized to delete this course.");
        }

        repo.deleteById(id);
        return "Course " + id + " Deleted Successfully";
    }
}





/*
why do we use a callback function in throwing errs ?
If this were allowed, Java would have to create the exception object before it even calls the orElseThrow() method.
Creating an Exception in Java (specifically capturing the Stack Trace) is a very expensive and heavy operation for the CPU.
If you use the callback () -> ..., the Exception is only created if the Optional is actually empty. If the user is found, that lambda function is never executed, and you save CPU and memory.
 */
