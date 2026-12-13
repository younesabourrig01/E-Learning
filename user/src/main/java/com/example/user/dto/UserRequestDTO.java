package com.example.user.dto;


import com.example.user.model.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class UserRequestDTO {
    @NotBlank(message = "Le prenom est obligatoire")
    private String firstName;
    @NotBlank(message = "Le nom est obligatoire")
    private String lastName;
    @NotBlank(message = "L'email est obligatoire")
    private String email;
    @NotNull(message = "Le rôle est obligatoire")
    private Role role;

    /* @NotBlank only works with CharSequence types (String, for example). */

    public UserRequestDTO(){}

    public String getFirstName()       { return firstName; }
    public String getLastName()        { return lastName; }
    public String getEmail()           { return email; }
    public Role getRole()            { return role; }

    // Setters
    public void setFirstName(String firstName)     { this.firstName = firstName; }
    public void setLastName(String lastName)       { this.lastName = lastName; }
    public void setEmail(String email)             { this.email = email; }
    public void setRole(Role role)               { this.role = role; }
}
