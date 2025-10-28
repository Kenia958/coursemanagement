package com.example.coursemanagement.repository;

import com.example.coursemanagement.model.Curriculum;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CurriculumRepository extends JpaRepository<Curriculum, Long> {
    List<Curriculum> findByAcademicYear(String academicYear);
}