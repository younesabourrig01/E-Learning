package com.example.course.dto;

public class CourseResponseDTO {
    private long id;
    private String titre;
    private int capacityMax;
    private long enseignantId;
    private String description;

    public CourseResponseDTO(){}

    public CourseResponseDTO(long id, String titre, int capacityMax, long enseignantId, String description){
        this.id = id;
        this.titre = titre;
        this.capacityMax = capacityMax;
        this.description = description;
        this.enseignantId = enseignantId;
    }

    //getters
    public long getId() {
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

}
