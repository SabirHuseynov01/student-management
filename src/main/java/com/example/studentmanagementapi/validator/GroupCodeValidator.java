package com.example.studentmanagementapi.validator;

import com.example.studentmanagementapi.annotations.ValidGroupCode;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.regex.Pattern;

public class GroupCodeValidator implements ConstraintValidator<ValidGroupCode, String> {

    private static final Pattern PATTERN = Pattern.compile("^[A-Z]{2}-\\d{3}$");


    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) return true;
        return PATTERN.matcher(value).matches();
    }
}
