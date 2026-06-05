package com.example.studentmanagementapi.mapper;

import com.example.studentmanagementapi.dto.StudentRequestDTO;
import com.example.studentmanagementapi.dto.response.CourseResponseDTO;
import com.example.studentmanagementapi.dto.response.StudentResponseDTO;
import com.example.studentmanagementapi.entity.StudentEntity;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class StudentMapper {

    public StudentEntity toEntity(StudentRequestDTO dto){
        return StudentEntity.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .age(dto.getAge())
                .email(dto.getEmail())
                .studentId(dto.getStudentId())
                .groupCode(dto.getGroupCode())
                .build();
    }

    public StudentResponseDTO toResponse(StudentEntity entity) {
        List<CourseResponseDTO> courses = entity.getCourses() == null
                ? Collections.emptyList()
                : entity.getCourses().stream()
                .map(course -> CourseResponseDTO.builder()
                        .id(course.getId())
                        .name(course.getName())
                        .duration(course.getDuration())
                        .build())
                .toList();

        return StudentResponseDTO.builder()
                .id(entity.getId())
                .studentId(entity.getStudentId())
                .firstName(entity.getFirstName())
                .lastName(entity.getLastName())
                .age(entity.getAge())
                .email(entity.getEmail())
                .groupCode(entity.getGroupCode())
                .gpa(entity.getGpa())
                .courses(courses)
                .build();
    }
}
