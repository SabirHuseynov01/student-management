package com.example.studentmanagementapi.validator;

import com.example.studentmanagementapi.annotations.ValidStudentId;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.regex.Pattern;

public class StudentIdValidator implements ConstraintValidator<ValidStudentId, String> {

    private static final Pattern PATTERN = Pattern.compile("^ST\\d{4}\\d{3}$");

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null ) return true;
        return PATTERN.matcher(value).matches();
    }
}
