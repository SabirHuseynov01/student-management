package com.example.studentmanagementapi.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentFilterRequest {

    private String firstName;
    private Integer minAge;
    private Integer maxAge;
    private Integer minGpa;
    private Integer maxGpa;
    private String courseName;
}
