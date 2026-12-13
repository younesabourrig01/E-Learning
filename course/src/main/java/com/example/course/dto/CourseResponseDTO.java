package com.example.course.dto;

public class CourseResponseDTO {
    private Long id;
    private String titre;
    private Integer capacityMax;
    private Long enseignantId;
    private String description;

    public CourseResponseDTO(){}

    public CourseResponseDTO(Long id, String titre, Integer capacityMax, Long enseignantId, String description){
        this.id = id;
        this.titre = titre;
        this.capacityMax = capacityMax;
        this.description = description;
        this.enseignantId = enseignantId;
    }

    //getters
    public Long getId() {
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

}
