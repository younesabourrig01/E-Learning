package com.example.course.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String titre;
    private String description;
    private int capacityMax;
    private long enseignantId;

    public Course() {}

    public Course(long id, String titre, String description, int capacityMax, long enseignantId){
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.capacityMax = capacityMax;
        this.enseignantId = enseignantId;
    }

    //getters
    public long getId(){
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
    public long getEnseignantId() {
        return enseignantId;
    }

    //setters
    public void setId(long id){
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
    public void setEnseignantId(long enseignantId) {
        this.enseignantId = enseignantId;
    }
}