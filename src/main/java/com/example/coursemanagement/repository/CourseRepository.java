package com.example.coursemanagement.repository;

import com.example.coursemanagement.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByTitleContainingOrCodeContaining(String title, String code);
    List<Course> findByLevel(String level);
    List<Course> findByTitleContainingOrCodeContainingAndLevel(String title, String code, String level);
}