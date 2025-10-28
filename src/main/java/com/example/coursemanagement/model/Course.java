package com.example.coursemanagement.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String title;
    private String code;
    private String level;
    private String teacher;
    private String duration;
    private Integer students;
    private String schedule;
    private String room;
    private String description;
    private Integer credits; // Nouveau champ
    
    @Enumerated(EnumType.STRING)
    private CourseStatus status;
    
    public Course() {
        this.status = CourseStatus.ACTIF;
        this.credits = 0; // Valeur par défaut
    }
}