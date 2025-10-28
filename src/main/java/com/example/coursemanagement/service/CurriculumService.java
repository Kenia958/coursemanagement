package com.example.coursemanagement.service;

import com.example.coursemanagement.model.*;
import com.example.coursemanagement.repository.CourseRepository;
import com.example.coursemanagement.repository.CurriculumRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CurriculumService {
    private final CurriculumRepository curriculumRepository;
    private final CourseRepository courseRepository;

    public Curriculum createCurriculum(String name, String academicYear, List<Long> courseIds, List<Integer> semesters) {
        Curriculum curriculum = new Curriculum();
        curriculum.setName(name);
        curriculum.setAcademicYear(academicYear);
        
        for (int i = 0; i < courseIds.size(); i++) {
            Course course = courseRepository.findById(courseIds.get(i))
                    .orElseThrow(() -> new RuntimeException("Course not found"));
            
            CurriculumCourse cc = new CurriculumCourse();
            cc.setCourse(course);
            cc.setSemester(semesters.get(i));
            curriculum.getCourses().add(cc);
        }
        
        return curriculumRepository.save(curriculum);
    }

    public List<Curriculum> getCurriculumsByYear(String year) {
        return curriculumRepository.findByAcademicYear(year);
    }
}