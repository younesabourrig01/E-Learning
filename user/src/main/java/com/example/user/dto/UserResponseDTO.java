package com.example.user.dto;

import com.example.user.model.Role;

public class UserResponseDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private Role role;

    public UserResponseDTO(){}

    public UserResponseDTO(Long id, String firstName, String lastName, String email, Role role) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.role = role;
    }

    //getters
    public Long getId()                { return id; }
    public String getFirstName()       { return firstName; }
    public String getLastName()        { return lastName; }
    public String getEmail()           { return email; }
    public Role getRole()              { return role; }
}
