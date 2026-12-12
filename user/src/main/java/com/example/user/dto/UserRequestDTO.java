package com.example.user.dto;


import jakarta.validation.constraints.NotBlank;

public class UserRequestDTO {
    @NotBlank(message = "Le prenom est obligatoire")
    private String firstName;
    @NotBlank(message = "Le nom est obligatoire")
    private String lastName;
    @NotBlank(message = "L'email est obligatoire")
    private String email;
    @NotBlank(message = "Le rôle est obligatoire")
    private String role;

    public UserRequestDTO(){}

    public String getFirstName()       { return firstName; }
    public String getLastName()        { return lastName; }
    public String getEmail()           { return email; }
    public String getRole()            { return role; }

    // Setters
    public void setFirstName(String firstName)     { this.firstName = firstName; }
    public void setLastName(String lastName)       { this.lastName = lastName; }
    public void setEmail(String email)             { this.email = email; }
    public void setRole(String role)               { this.role = role; }


}
