package com.example.coursemanagement;

import com.example.coursemanagement.model.Course;
import com.example.coursemanagement.repository.CourseRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class CourseRepositoryTest {

    @Autowired
    private CourseRepository courseRepository;

    @Test
    public void whenFindByTitleContainingOrCodeContaining_thenReturnCourses() {
        // Given
        Course course = new Course();
        course.setTitle("Mathématiques Avancées");
        course.setCode("MATH-202");
        courseRepository.save(course);

        // When
        List<Course> found = courseRepository.findByTitleContainingOrCodeContaining("Math", "Math");

        // Then
        assertThat(found).isNotEmpty();
        assertThat(found.get(0).getTitle()).isEqualTo(course.getTitle());
    }

    @Test
    public void whenFindByLevel_thenReturnCourses() {
        // Given
        Course course = new Course();
        course.setLevel("Terminale");
        courseRepository.save(course);

        // When
        List<Course> found = courseRepository.findByLevel("Terminale");

        // Then
        assertThat(found).isNotEmpty();
        assertThat(found.get(0).getLevel()).isEqualTo("Terminale");
    }
}