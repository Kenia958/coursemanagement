package com.example.coursemanagement;

import com.example.coursemanagement.model.Course;
import com.example.coursemanagement.repository.CourseRepository;
import com.example.coursemanagement.service.CourseServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CourseServiceTest {

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private CourseServiceImpl courseService;

    private Course course;

    @BeforeEach
    public void setup() {
        course = new Course();
        course.setId(1L);
        course.setTitle("Mathématiques Avancées");
        course.setCode("MATH-202");
        course.setLevel("Terminale");
    }

    @Test
    public void whenGetAllCourses_thenReturnCourseList() {
        given(courseRepository.findAll()).willReturn(Arrays.asList(course));

        List<Course> courses = courseService.getAllCourses();

        assertThat(courses).isNotEmpty();
        assertThat(courses.size()).isEqualTo(1);
    }

    @Test
    public void whenGetCourseById_thenReturnCourse() {
        given(courseRepository.findById(1L)).willReturn(Optional.of(course));

        Course found = courseService.getCourseById(1L);

        assertThat(found).isNotNull();
        assertThat(found.getTitle()).isEqualTo("Mathématiques Avancées");
    }

    @Test
    public void whenSaveCourse_thenReturnSavedCourse() {
        given(courseRepository.save(any(Course.class))).willReturn(course);

        Course saved = courseService.saveCourse(course);

        assertThat(saved).isNotNull();
        verify(courseRepository, times(1)).save(any(Course.class));
    }

    @Test
    public void whenUpdateCourse_thenReturnUpdatedCourse() {
        given(courseRepository.findById(1L)).willReturn(Optional.of(course));
        given(courseRepository.save(any(Course.class))).willReturn(course);

        Course updatedDetails = new Course();
        updatedDetails.setTitle("Updated Title");

        Course updated = courseService.updateCourse(1L, updatedDetails);

        assertThat(updated.getTitle()).isEqualTo("Updated Title");
    }

    @Test
    public void whenDeleteCourse_thenVerifyDeletion() {
        given(courseRepository.findById(1L)).willReturn(Optional.of(course));
        doNothing().when(courseRepository).delete(course);

        courseService.deleteCourse(1L);

        verify(courseRepository, times(1)).delete(course);
    }
}