package com.example.coursemanagement.controller;

import com.example.coursemanagement.model.Course;
import com.example.coursemanagement.service.CourseService;
import com.example.coursemanagement.service.PDFGeneratorService;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;
    private final PDFGeneratorService pdfGeneratorService;

    public CourseController(CourseService courseService, PDFGeneratorService pdfGeneratorService) {
        this.courseService = courseService;
        this.pdfGeneratorService = pdfGeneratorService;
    }

    @GetMapping(value = "/{id}/pdf")
public ResponseEntity<byte[]> generateCoursePDF(@PathVariable Long id) throws Exception {
    Course course = courseService.getCourseById(id);
    ByteArrayInputStream bis = pdfGeneratorService.generateCoursePDF(course);
    
    byte[] pdfBytes = bis.readAllBytes();
    
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_PDF);
    headers.setContentDisposition(ContentDisposition.builder("attachment")
            .filename("fiche_cours_" + course.getCode() + ".pdf")
            .build());
    
    return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
}
    
    // ... autres méthodes existantes


    @GetMapping
    public List<Course> getAllCourses(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String level) {
        return courseService.searchCourses(search, level);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.getCourseById(id));
    }

    @PostMapping
    public Course createCourse(@RequestBody Course course) {
        return courseService.saveCourse(course);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable Long id, @RequestBody Course courseDetails) {
        return ResponseEntity.ok(courseService.updateCourse(id, courseDetails));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.ok().build();
    }
}