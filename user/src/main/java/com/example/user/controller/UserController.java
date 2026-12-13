package com.example.user.controller;

import com.example.user.dto.UserRequestDTO;
import com.example.user.dto.UserResponseDTO;
import com.example.user.model.User;
import com.example.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    final UserService service;
    public UserController(UserService service){
        this.service = service;
    }

    //get all users
    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        return ResponseEntity.ok(service.getAllUsers());
    }

    //get all ENSEIGNANTS
    @GetMapping("/enseignants")
    public ResponseEntity<List<UserResponseDTO>> getAllEnseignants() {
        return ResponseEntity.ok(service.getUsersByRole("ENSEIGNANT"));
    }

    //get all ADMINS
    @GetMapping("/admins")
    public ResponseEntity<List<UserResponseDTO>> getAllAdmins() {
        return ResponseEntity.ok(service.getUsersByRole("ADMIN"));
    }

    //get all STUDENTS
    @GetMapping("/students")
    public ResponseEntity<List<UserResponseDTO>> getAllStudents() {
        return ResponseEntity.ok(service.getUsersByRole("STUDENT"));
    }

    // 5. Get user by ID
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getUserById(id));
    }

    //create user
    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserRequestDTO requestDTO) {
        UserResponseDTO createdUser = service.createUser(requestDTO);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    //update user
    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable Long id, @Valid @RequestBody UserRequestDTO requestDTO) {
        UserResponseDTO updatedUser = service.updateUser(id, requestDTO);
        return ResponseEntity.ok(updatedUser);
    }

    //delete user
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        String message = service.deleteUser(id);
        return ResponseEntity.ok(message);
    }
}
