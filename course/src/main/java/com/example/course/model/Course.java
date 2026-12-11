package com.example.course.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private String description;
    private int capacityMax;
    private Long enseignantId;

    public Course() {}

    public Course(Long id, String titre, String description, int capacityMax, Long enseignantId){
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
    public int getCapacityMax() {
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