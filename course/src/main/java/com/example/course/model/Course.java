package com.example.course.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;

@Entity
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Le titre est obligatoire")
    private String titre;
    @NotBlank(message = "La description est obligatoire")
    private String description;
    @NotNull(message = "La capacité maximale est obligatoire")
    @Min(value = 1, message = "La capacité doit être au moins de 1 étudiant")
    private Integer capacityMax;
    @NotNull(message = "L'ID de l'enseignant est obligatoire")
    @Positive(message = "L'ID de l'enseignant doit être un nombre positif")
    private Long enseignantId;

    public Course() {}

    public Course(Long id, String titre, String description, Integer capacityMax, Long enseignantId){
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.capacityMax = capacityMax;
        this.enseignantId = enseignantId;
    }

    //getters
    public Long getId(){
        return id;
    }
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
    public void setId(Long id){
        this.id = id;
    }
    public void setCapacityMax(int capacityMax) {
        this.capacityMax = capacityMax;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setTitre(String titre) {
        this.titre = titre;
    }
    public void setEnseignantId(Long enseignantId) {
        this.enseignantId = enseignantId;
    }
}