package com.example.studentmanagementapi.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StudentResponseDTO {

    private Long id;
    private String studentId;
    private String firstName;
    private String lastName;
    private Integer age;
    private String email;
    private String groupCode;
    private Double gpa;
    private List<CourseResponseDTO> courses;
}
