package com.example.course.service;

import com.example.course.dto.CourseRequestDTO;
import com.example.course.dto.CourseResponseDTO;
import com.example.course.exception.ResourceNotFoundException;
import com.example.course.model.Course;
import com.example.course.model.User;
import com.example.course.repository.CourseRepository;
import com.example.course.client.UserFeignClient;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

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
    public CourseResponseDTO create(CourseRequestDTO cource){
        final User enseignant = client.getUserById(cource.getEnseignantId())
                .orElseThrow(() -> new ResourceNotFoundException("Enseignant doesn't exist"));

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
    public List<CourseResponseDTO> getAllCouByEnsId(Long id){
        final User ens = client.getUserById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enseignant doesn't exist"));

        return repo.findByEnseignantId(ens.getId())
                .stream()
                .map(this::toCoudResDTO)
                .toList();
    }
    //update course
    //get course by id
    //delete course
}
