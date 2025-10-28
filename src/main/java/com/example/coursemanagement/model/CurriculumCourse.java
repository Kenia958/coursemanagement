package com.example.coursemanagement.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class CurriculumCourse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    private Course course;
    
    private int semester; // 1 ou 2
    private boolean isOptional;
}