package com.example.announcement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class AnnRequestDTO {

    @NotNull(message = "L'identifiant de l'admin est obligatoire")
    private Long adminId;

    @NotBlank(message = "Le titre est obligatoire")
    @Size(max = 150, message = "Le titre ne doit pas dépasser 150 caractères")
    private String title;

    @NotBlank(message = "Le message est obligatoire")
    @Size(max = 1000, message = "Le message ne doit pas dépasser 1000 caractères")
    private String message;

    public AnnRequestDTO() {}

    public AnnRequestDTO(Long adminId, String title, String message) {
        this.adminId = adminId;
        this.title = title;
        this.message = message;
    }

    public Long getAdminId() { return adminId; }
    public void setAdminId(Long adminId) { this.adminId = adminId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
