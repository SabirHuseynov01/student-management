package com.example.studentmanagementapi.service;

import com.example.studentmanagementapi.dto.StudentFilterRequest;
import com.example.studentmanagementapi.dto.StudentRequestDTO;
import com.example.studentmanagementapi.dto.response.StudentResponseDTO;
import org.springframework.data.domain.Page;



public interface StudentService {

    void createStudent(StudentRequestDTO request);
    void updateStudent(StudentRequestDTO request);
    Page<StudentResponseDTO> filter(StudentFilterRequest filterRequest, int page, int size);


}
