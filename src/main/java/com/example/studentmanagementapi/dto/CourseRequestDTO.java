package com.example.studentmanagementapi.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CourseRequestDTO {

    @NotNull(message = "Student ID`nin yazilmasi mutleqdir")
    private Long studentId;

    @NotBlank(message = "Kursun adi yazilmasi mutleqdir")
    private String name;

    @NotNull(message = "Muddetin yazilmasi mutleqdir")
    @Min(value = 3, message = "Kurs muddeti minimum 3 ay olmalidir")
    private Integer duration;
}
