package com.example.studentmanagementapi.mapper;

import com.example.studentmanagementapi.dto.response.CourseResponseDTO;
import com.example.studentmanagementapi.entity.CourseEntity;
import org.springframework.stereotype.Component;

@Component
public class CourseMapper {

    public CourseResponseDTO toResponse(CourseEntity entity) {
        return CourseResponseDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .duration(entity.getDuration())
                .build();
    }
}
