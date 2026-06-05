package com.example.studentmanagementapi.service;

import com.example.studentmanagementapi.dto.CourseRequestDTO;
import com.example.studentmanagementapi.dto.response.CourseResponseDTO;

public interface CourseService {
    CourseResponseDTO createCourse(CourseRequestDTO request);
}
