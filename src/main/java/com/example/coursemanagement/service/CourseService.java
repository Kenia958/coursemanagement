package com.example.coursemanagement.service;

import com.example.coursemanagement.model.Course;
import java.util.List;

public interface CourseService {
    List<Course> getAllCourses();
    Course getCourseById(Long id);
    Course saveCourse(Course course);
    Course updateCourse(Long id, Course course);
    void deleteCourse(Long id);
    List<Course> searchCourses(String searchTerm, String level);
}

