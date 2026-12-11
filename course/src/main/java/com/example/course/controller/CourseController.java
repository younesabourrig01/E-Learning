package com.example.course.controller;

import com.example.course.dto.CourseRequestDTO;
import com.example.course.dto.CourseResponseDTO;
import com.example.course.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService service;
    public CourseController(CourseService service){
        this.service = service;
    }

    //Create course
    @PostMapping
    public ResponseEntity<CourseResponseDTO> createCourse(@RequestBody CourseRequestDTO courseRequest) {
        CourseResponseDTO createdCourse = service.createCourse(courseRequest);
        return new ResponseEntity<>(createdCourse, HttpStatus.CREATED);
    }

    //Get all courses
    @GetMapping
    public ResponseEntity<List<CourseResponseDTO>> getAllCourses() {
        List<CourseResponseDTO> courses = service.getAllCourses();
        return ResponseEntity.ok(courses);
    }

    //Get all courses by teacher ID
    @GetMapping("/enseignant/{enseignantId}")
    public ResponseEntity<List<CourseResponseDTO>> getAllCouByEnsId(@PathVariable Long enseignantId) {
        List<CourseResponseDTO> courses = service.getAllCouByEnsId(enseignantId);
        return ResponseEntity.ok(courses);
    }

    //Update course
    @PutMapping("/{id}/enseignant/{enseignantId}")
    public ResponseEntity<CourseResponseDTO> updateCourse
            (
                @PathVariable Long id,
                @PathVariable Long enseignantId,
                @RequestBody CourseRequestDTO courseRequest
            )
    {
        CourseResponseDTO updatedCourse = service.updateCourse(courseRequest, id, enseignantId);
        return ResponseEntity.ok(updatedCourse);
    }

    //Get course by ID
    @GetMapping("/{id}")
    public ResponseEntity<CourseResponseDTO> getCrsById(@PathVariable Long id) {
        CourseResponseDTO course = service.getCrsById(id);
        return ResponseEntity.ok(course);
    }

    //Delete course
    @DeleteMapping("/{id}/enseignant/{enseignantId}")
    public ResponseEntity<String> deleteCourse
        (
            @PathVariable Long id,
            @PathVariable Long enseignantId
        )
    {

        String message = service.deleteCourse(id, enseignantId);
        return ResponseEntity.ok(message);
    }
}
