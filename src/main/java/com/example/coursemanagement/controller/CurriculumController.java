package com.example.coursemanagement.controller;

import com.example.coursemanagement.model.Curriculum;
import com.example.coursemanagement.service.CurriculumService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/curriculums")
@RequiredArgsConstructor
public class CurriculumController {
    private final CurriculumService curriculumService;

    @PostMapping
    public ResponseEntity<Curriculum> createCurriculum(
            @RequestParam String name,
            @RequestParam String academicYear,
            @RequestParam List<Long> courseIds,
            @RequestParam List<Integer> semesters) {
        return ResponseEntity.ok(
            curriculumService.createCurriculum(name, academicYear, courseIds, semesters)
        );
    }

    @GetMapping("/by-year/{year}")
    public ResponseEntity<List<Curriculum>> getByYear(@PathVariable String year) {
        return ResponseEntity.ok(curriculumService.getCurriculumsByYear(year));
    }
}