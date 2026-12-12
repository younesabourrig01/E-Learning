package com.example.user.service;

import com.example.user.dto.UserResponseDTO;
import com.example.user.exception.ResourceNotFoundException;
import com.example.user.model.Role;
import com.example.user.model.User;
import com.example.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    final UserRepository repo;
    public UserService(UserRepository repo){
        this.repo = repo;
    }

    public UserResponseDTO toUserResDto(User user){
        return new UserResponseDTO(
            user.getId(),
            user.getFirstName(),
            user.getLastName(),
            user.getEmail(),
            user.getRole()
        );
    }

    //get all users
    public List<UserResponseDTO> getAllUsers(){
        return repo.findAll()
                .stream()
                .map(this::toUserResDto)
                .toList();
    }
    //get All by Role
    public List<UserResponseDTO> getUsersByRole(String roleStr) {
        Role role = Role.fromString(roleStr);
        return repo.findByRole(role)
                .stream()
                .map(this::toUserResDto)
                .toList();
    }

    //get User By ID
    public UserResponseDTO getUserById(Long id) {
        User user = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));
        return toUserResDto(user);
    }

    //create User
    public UserResponseDTO createUser(User user) {
        User savedUser = repo.save(user);
        return toUserResDto(savedUser);
    }

    //update User
    public UserResponseDTO updateUser(Long id, User updatedUser) {
        User existingUser = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));

        existingUser.setFirstName(updatedUser.getFirstName());
        existingUser.setLastName(updatedUser.getLastName());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setRole(updatedUser.getRole());

        User savedUser = repo.save(existingUser);
        return toUserResDto(savedUser);
    }

    //delete User
    public String deleteUser(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("User not found with ID: " + id);
        }
        repo.deleteById(id);

        return "Course " + id + " Deleted Successfully";
    }
}