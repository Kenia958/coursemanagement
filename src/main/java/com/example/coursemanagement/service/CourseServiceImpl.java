package com.example.coursemanagement.service;

import com.example.coursemanagement.model.Course;
import com.example.coursemanagement.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @Override
    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cours non trouvé avec l'id: " + id));
    }

    @Override
    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }

    @Override
    public Course updateCourse(Long id, Course courseDetails) {
        Course course = getCourseById(id);
        
        course.setTitle(courseDetails.getTitle());
        course.setCode(courseDetails.getCode());
        course.setLevel(courseDetails.getLevel());
        course.setTeacher(courseDetails.getTeacher());
        course.setDuration(courseDetails.getDuration());
        course.setStudents(courseDetails.getStudents());
        course.setSchedule(courseDetails.getSchedule());
        course.setRoom(courseDetails.getRoom());
        course.setDescription(courseDetails.getDescription());
        course.setStatus(courseDetails.getStatus());
        
        return courseRepository.save(course);
    }

    @Override
    public void deleteCourse(Long id) {
        Course course = getCourseById(id);
        courseRepository.delete(course);
    }

    @Override
    public List<Course> searchCourses(String searchTerm, String level) {
        if (searchTerm != null && !searchTerm.isEmpty() && level != null && !level.isEmpty()) {
            return courseRepository.findByTitleContainingOrCodeContainingAndLevel(searchTerm, searchTerm, level);
        } else if (searchTerm != null && !searchTerm.isEmpty()) {
            return courseRepository.findByTitleContainingOrCodeContaining(searchTerm, searchTerm);
        } else if (level != null && !level.isEmpty()) {
            return courseRepository.findByLevel(level);
        } else {
            return getAllCourses();
        }
    }
}