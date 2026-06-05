package com.example.studentmanagementapi.dto;

import com.example.studentmanagementapi.annotations.ValidGroupCode;
import com.example.studentmanagementapi.annotations.ValidStudentId;
import com.example.studentmanagementapi.groups.CreateGroup;
import com.example.studentmanagementapi.groups.UpdateGroup;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentRequestDTO {

    @Null(groups = CreateGroup.class, message = "ID create zamani null olmalidir")
    @NotNull(groups = UpdateGroup.class, message = "ID update zamani teleb olunur")
    private Long id;

    @NotBlank(groups = CreateGroup.class, message = "Student ID`nin yazilmasi mutleqdir")
    @ValidStudentId(groups = {CreateGroup.class, UpdateGroup.class})
    private String studentId;

    @NotBlank(groups = CreateGroup.class, message = "Adin yazilmasi mutleqdir")
    @Size(min = 3,groups = {CreateGroup.class, UpdateGroup.class}, message = "Ad en azi 3 xarakterden ibaret olamlidir")
    private String firstName;

    @NotBlank(groups = CreateGroup.class, message = "Soyadin yazilmasi mutleqdir")
    @Size(min = 3, groups = {CreateGroup.class, UpdateGroup.class}, message = "Soyadin en azi 6 xarakterden ibaret olamlidir")
    private String lastName;

    @NotNull(groups = CreateGroup.class , message = "Yas bos olabilmez")
    @Min(value = 16, groups = {CreateGroup.class, UpdateGroup.class}, message = "Minimum yas 16 olmalidir")
    @Max(value = 65, groups = {CreateGroup.class, UpdateGroup.class}, message = "Maximum yas 65 olmalidir")
    private Integer age;

    @NotBlank(groups = CreateGroup.class, message = "Email yazilmasi mutleqdir")
    @Email(groups = {CreateGroup.class, UpdateGroup.class}, message = "Email formati yanlisdir")
    private String email;


    @NotBlank(groups = CreateGroup.class, message = "Group kodu yazilmasi mutleqdir")
    @ValidGroupCode(groups = {CreateGroup.class, UpdateGroup.class})
    private String groupCode;

}
