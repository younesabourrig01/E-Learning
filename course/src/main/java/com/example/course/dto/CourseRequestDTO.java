package com.example.course.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CourseRequestDTO {
    @NotBlank(message = "Le nom est obligatoire")
    private String titre;
    @Positive
    private Integer capacityMax;
    @NotNull(message = "L'identifiant de l'enseignant est obligatoire")
    private Long enseignantId;
    private String description;

    public CourseRequestDTO(){}

    //getters
    public String getTitre() {
        return titre;
    }
    public String getDescription() {
        return description;
    }
    public Integer getCapacityMax() {
        return capacityMax;
    }
    public Long getEnseignantId() {
        return enseignantId;
    }

    //setters
    public void setCapacityMax(int capacityMax) {
        this.capacityMax = capacityMax;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setTitre(String titre) {
        this.titre = titre;
    }
    public void setEnseignantId(long enseignantId) {
        this.enseignantId = enseignantId;
    }
}

