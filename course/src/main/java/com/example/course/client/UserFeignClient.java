package com.example.course.client;

import com.example.course.model.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@FeignClient(
        name = "user",
        url = "${user.url}"
)
public interface UserFeignClient {
    @GetMapping("/users/{id}")
    Optional<User> getUserById(@PathVariable Long id);
}



