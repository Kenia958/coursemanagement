package com.example.coursemanagement;

import com.example.coursemanagement.controller.CourseController;
import com.example.coursemanagement.model.Course;
import com.example.coursemanagement.service.CourseService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;
import static org.mockito.BDDMockito.willDoNothing;

@ExtendWith(MockitoExtension.class)
public class CourseControllerTest {

    @Mock
    private CourseService courseService;

    @InjectMocks
    private CourseController courseController;

    private Course course;

    @BeforeEach
    public void setup() {
        course = new Course();
        course.setId(1L);
        course.setTitle("Mathématiques Avancées");
        course.setCode("MATH-202");
    }

    @Test
    public void whenGetAllCourses_thenReturnCourseList() {
        // Arrange
        List<Course> courses = Arrays.asList(course);
        given(courseService.getAllCourses()).willReturn(courses);

        // Act
        List<Course> response = courseController.getAllCourses(null, null);

        // Assert
        assertThat(response)
            .isNotNull()
            .isNotEmpty()
            .hasSize(1)
            .first()
            .extracting(Course::getTitle)
            .isEqualTo("Mathématiques Avancées");
    }

    @Test
    public void whenGetCourseById_thenReturnCourse() {
        // Arrange
        given(courseService.getCourseById(1L)).willReturn(course);

        // Act
        ResponseEntity<Course> response = courseController.getCourseById(1L);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody())
            .isNotNull()
            .extracting(Course::getTitle)
            .isEqualTo("Mathématiques Avancées");
    }

    @Test
    public void whenSaveCourse_thenReturnSavedCourse() {
        // Arrange
        given(courseService.saveCourse(any(Course.class))).willReturn(course);

        // Act
        Course response = courseController.createCourse(course);

        // Assert
        assertThat(response)
            .isNotNull()
            .extracting(Course::getId)
            .isEqualTo(1L);
    }

    @Test
    public void whenUpdateCourse_thenReturnUpdatedCourse() {
        // Arrange
        given(courseService.updateCourse(anyLong(), any(Course.class))).willReturn(course);

        // Act
        ResponseEntity<Course> response = courseController.updateCourse(1L, course);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody())
            .isNotNull()
            .extracting(Course::getId)
            .isEqualTo(1L);
    }

    @Test
    public void whenDeleteCourse_thenReturnNoContent() {
        // Arrange
        willDoNothing().given(courseService).deleteCourse(1L);

        // Act
        ResponseEntity<?> response = courseController.deleteCourse(1L);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
        verify(courseService, times(1)).deleteCourse(1L);
    }
}