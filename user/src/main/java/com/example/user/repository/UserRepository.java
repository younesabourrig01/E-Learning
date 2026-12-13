package com.example.user.repository;

import com.example.user.model.Role;
import com.example.user.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByRole(Role role);
    boolean existsByEmail(String email);
}
