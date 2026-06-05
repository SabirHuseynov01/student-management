package com.example.studentmanagementapi.controller;

import com.example.studentmanagementapi.dto.CourseRequestDTO;
import com.example.studentmanagementapi.dto.response.CourseResponseDTO;
import com.example.studentmanagementapi.groups.CreateGroup;
import com.example.studentmanagementapi.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    public CourseResponseDTO createCourse(@Validated(CreateGroup.class) @RequestBody CourseRequestDTO request){
        return courseService.createCourse(request);
    }
}
