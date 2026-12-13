package com.example.user.service;

import com.example.user.dto.UserRequestDTO;
import com.example.user.dto.UserResponseDTO;
import com.example.user.exception.ResourceNotFoundException;
import com.example.user.exception.DuplicateResourceException;
import com.example.user.model.Role;
import com.example.user.model.User;
import com.example.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public UserResponseDTO toUserResDto(User user) {
        return new UserResponseDTO(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getRole()
        );
    }

    private User toEntity(UserRequestDTO dto) {
        User user = new User();
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole());
        return user;
    }

    //Get All Users
    public List<UserResponseDTO> getAllUsers() {
        return repo.findAll()
                .stream()
                .map(this::toUserResDto)
                .toList();
    }

    //Get All by Role
    public List<UserResponseDTO> getUsersByRole(String roleStr) {
        Role role = Role.fromString(roleStr);
        return repo.findByRole(role)
                .stream()
                .map(this::toUserResDto)
                .toList();
    }

    //Get User By ID
    public UserResponseDTO getUserById(Long id) {
        User user = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));
        return toUserResDto(user);
    }

    //Create User
    public UserResponseDTO createUser(UserRequestDTO requestDTO) {
        if (repo.existsByEmail(requestDTO.getEmail())) {
            throw new DuplicateResourceException("Un utilisateur avec cet email existe déjà : " + requestDTO.getEmail());
        }

        User userToSave = toEntity(requestDTO);
        User savedUser = repo.save(userToSave);

        return toUserResDto(savedUser);
    }

    //Update User
    public UserResponseDTO updateUser(Long id, UserRequestDTO requestDTO) {
        User existingUser = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));


        if (!existingUser.getEmail().equals(requestDTO.getEmail()) && repo.existsByEmail(requestDTO.getEmail())) {
            throw new DuplicateResourceException("Un autre utilisateur utilise déjà cet email : " + requestDTO.getEmail());
        }

        existingUser.setFirstName(requestDTO.getFirstName());
        existingUser.setLastName(requestDTO.getLastName());
        existingUser.setEmail(requestDTO.getEmail());
        existingUser.setRole(requestDTO.getRole());

        User savedUser = repo.save(existingUser);
        return toUserResDto(savedUser);
    }

    // --- 6. Delete User ---
    public String deleteUser(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("User not found with ID: " + id);
        }
        repo.deleteById(id);

        return "User " + id + " Deleted Successfully"; // Fixed "Course" typo
    }
}