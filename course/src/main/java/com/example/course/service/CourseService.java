package com.example.course.service;

import com.example.course.model.Course;
import com.example.course.repository.CourseRepository;

public class CourseService {

    final CourseRepository repo;
    public CourseService(CourseRepository repo){
        this.repo = repo;
    }

    //create course
    public Course create(Course course){
        return course;
    }
    //get all courses
    //get courses by ens id
    //update course
    //delete course
}
