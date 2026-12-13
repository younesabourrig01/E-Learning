package com.example.enrollment.client;

import com.example.enrollment.model.Course;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

@FeignClient(
        name = "course",
        url = "${course.url}"
)
public interface CourseFeignClient {
    @GetMapping("/course/{id}")
    Optional<Course> getCourseById(@PathVariable Long id);
}



