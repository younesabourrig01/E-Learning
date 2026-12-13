package com.example.enrollment.model;

import jakarta.validation.constraints.*;

public class Course {
    @NotBlank(message = "L'ID est obligatoire")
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
    public void setCapacityMax(Integer capacityMax) {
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



/*
 * =======================================================================================
 * PRIMITIVES vs WRAPPERS (Objects) IN JAVA
 * =======================================================================================
 *
 * PRIMITIVES (int, long, double, boolean, char)
 * -> Stored directly in memory. Very fast, low memory.
 * -> CANNOT be null. Default value is 0, 0.0, or false.
 * -> Use when doing math or loops (e.g., for(int i=0; i<10; i++)).
 *
 * WRAPPERS (Integer, Long, Double, Boolean, Character)
 * -> Objects that "wrap" a primitive value.
 * -> CAN be null. Default value is null.
 * -> REQUIRED for Spring Boot, JPA, and Jackson (JSON).
 *
 * =======================================================================================
 * TABLE OF EQUIVALENTS
 * =======================================================================================
 *
 * | Primitive | Wrapper   | Use Case Example |
 * |-----------|-----------|------------------|
 * | byte      | Byte      | File I/O, raw binary data. |
 * | short     | Short     | Rarely used (memory saving). |
 * | int       | Integer   | Math, loops, array indexes. |
 * | long      | Long      | Database IDs, timestamps, huge numbers. |
 * | float     | Float     | Rarely used (precision issues). |
 * | double    | Double    | Math, coordinates, prices, scientific data. |
 * | boolean   | Boolean   | True/False flags. |
 * | char      | Character | Single characters (e.g., 'A', 'x'). |
 *
 * =======================================================================================
 * WHEN TO USE WHICH? (The Golden Rules)
 * =======================================================================================
 *
 * 1. IN ENTITIES / DTOs (Spring Boot):
 *    ALWAYS use Wrappers (Long, Integer, Double).
 *    Why? Because if the frontend sends JSON without a field, the DB needs to know it's "null",
 *    not "0". Also, validation annotations (@NotNull) only work on Wrappers.
 *    * Example: private Long id; private Integer capacityMax;
 *
 * 2. FOR MATH / LOCAL VARIABLES:
 *    Use Primitives (long, int, double).
 *    Why? They are faster and don't create unnecessary objects in memory.
 *    * Example: int totalStudents = 0; for(int i=0; i<10; i++) ...
 *
 * 3. DATABASE IDs:
 *    ALWAYS use 'Long' (Wrapper). IDs can exceed the size of 'int' (2 billion),
 *    and IDs should never be null.
 *
 * 4. NUMBERS THAT CAN BE DECIMALS (Prices, Grades):
 *    Use 'Double' or 'BigDecimal'. (If it's real money, use BigDecimal for exact precision).
 *
 * =======================================================================================
 * ⚠️ THE #1 BEGINNER MISTAKE TO AVOID:
 * =======================================================================================
 * Using @NotNull on an 'int':
 * @NotNull
 * private int capacity; // ❌ WILL CRASH! @NotNull only works on Objects (Integer).
 *
 * If a primitive 'int' is missing in JSON, Java sets it to 0. The annotation is ignored.
 * If you want to force the JSON to include the field, you MUST use 'Integer'.
 */