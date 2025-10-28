package com.example.coursemanagement.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
public class Curriculum {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name; // Ex: "Licence 1 Informatique"
    private String academicYear; // Ex: "2023-2024"
    
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "curriculum_id")
    private List<CurriculumCourse> courses;
}