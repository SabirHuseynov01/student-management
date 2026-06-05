package com.example.studentmanagementapi.controller;

import com.example.studentmanagementapi.dto.StudentFilterRequest;
import com.example.studentmanagementapi.dto.StudentRequestDTO;
import com.example.studentmanagementapi.dto.response.StudentResponseDTO;
import com.example.studentmanagementapi.groups.CreateGroup;
import com.example.studentmanagementapi.groups.UpdateGroup;
import com.example.studentmanagementapi.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public void createStudent(@Validated(CreateGroup.class) @RequestBody StudentRequestDTO request) {
        studentService.createStudent(request);
    }

    @PutMapping("/{id}")
    public void updateStudent(@Validated(UpdateGroup.class) @RequestBody StudentRequestDTO request) {
        studentService.updateStudent(request);
    }

    @GetMapping("/filter")
    public Page<StudentResponseDTO> filter(
                                                   @ModelAttribute StudentFilterRequest filterRequest,
                                                   @RequestParam(defaultValue = "0") int page,
                                                   @RequestParam(defaultValue = "10") int size) {
        return studentService.filter(filterRequest, page, size);
    }
}
