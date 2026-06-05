package com.example.studentmanagementapi.service.impl;

import com.example.studentmanagementapi.dto.CourseRequestDTO;
import com.example.studentmanagementapi.dto.response.CourseResponseDTO;
import com.example.studentmanagementapi.entity.CourseEntity;
import com.example.studentmanagementapi.entity.StudentEntity;
import com.example.studentmanagementapi.mapper.CourseMapper;
import com.example.studentmanagementapi.repository.CourseRepository;
import com.example.studentmanagementapi.repository.StudentRepository;
import com.example.studentmanagementapi.service.CourseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final CourseMapper courseMapper;

    @Override
    public CourseResponseDTO createCourse(CourseRequestDTO request) {
        log.debug("createCourse() çağırıldı: studentId={}, courseName={}",
                request.getStudentId(), request.getName());

        StudentEntity student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> {
                    log.warn("Student tapılmadı: id={}", request.getStudentId());
                    return new RuntimeException("Student tapılmadı");
                });

        CourseEntity course = CourseEntity.builder()
                .name(request.getName())
                .duration(request.getDuration())
                .student(student)
                .build();

        CourseEntity saved = courseRepository.save(course);

        log.info("Kurs yaradıldı: name={}, studentId={}",
                request.getName(), request.getStudentId());

        return courseMapper.toResponse(saved);
    }
}
