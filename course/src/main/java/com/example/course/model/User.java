package com.example.course.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class User {

    @NotNull(message = "L'id est obligatoire")
    private long id;
    @NotBlank(message = "Le prénom est obligatoire")
    private String firstName;
    @NotBlank(message = "Le nom est obligatoire")
    private String lastName;
    @NotBlank(message = "L'email est obligatoire")
    private String email;
    @NotBlank(message = "Le rôle est obligatoire")
    private String role;

    public User() {
    }

    // 2) All-args constructor — handy for tests / manual creation
    public User(long id, String firstName, String lastName, String email, String role) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.role = role;
    }

    // Getters
    public Long getId()                { return id; }
    public String getFirstName()       { return firstName; }
    public String getLastName()        { return lastName; }
    public String getEmail()           { return email; }
    public String getRole()            { return role; }

    // Setters
    public void setId(Long id)                     { this.id = id; }
    public void setFirstName(String firstName)     { this.firstName = firstName; }
    public void setLastName(String lastName)       { this.lastName = lastName; }
    public void setEmail(String email)             { this.email = email; }
    public void setRole(String role)               { this.role = role; }
}