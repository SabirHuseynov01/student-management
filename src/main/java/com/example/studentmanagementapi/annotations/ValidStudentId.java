package com.example.studentmanagementapi.annotations;

import com.example.studentmanagementapi.validator.StudentIdValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = StudentIdValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidStudentId {
    String message() default "Student id formati xetalidir";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}


