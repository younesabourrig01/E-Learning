package com.example.announcement.client;

import com.example.announcement.model.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

@FeignClient(
        name = "user",
        url = "${user.url}"
)
public interface UserFeignClient {
    @GetMapping("/users/{id}")
    Optional<User> getUserById(@PathVariable Long id);
}



