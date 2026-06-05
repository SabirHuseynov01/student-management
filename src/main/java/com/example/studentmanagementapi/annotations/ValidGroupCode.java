package com.example.studentmanagementapi.annotations;

import com.example.studentmanagementapi.validator.GroupCodeValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = GroupCodeValidator.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidGroupCode {

    String message() default "Group kodu duzgun deyil";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
