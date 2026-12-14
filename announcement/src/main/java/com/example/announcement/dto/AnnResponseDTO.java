package com.example.announcement.dto;

import java.time.LocalDateTime;

public class AnnResponseDTO {

    private Long id;
    private String title;
    private String message;
    private Long adminId;
    private LocalDateTime createdAt;

    public AnnResponseDTO() {}

    public AnnResponseDTO(Long id, String title, String message, Long adminId, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.message = message;
        this.adminId = adminId;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Long getAdminId() { return adminId; }
    public void setAdminId(Long adminId) { this.adminId = adminId; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}

