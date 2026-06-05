package com.example.studentmanagementapi.service.specification;

import com.example.studentmanagementapi.dto.StudentFilterRequest;
import com.example.studentmanagementapi.entity.CourseEntity;
import com.example.studentmanagementapi.entity.StudentEntity;
import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class StudentSpecification {

    public static Specification<StudentEntity> filter(StudentFilterRequest filter){

        return (Root<StudentEntity> root, CriteriaQuery<?> query, CriteriaBuilder cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filter.getFirstName() != null && !filter.getFirstName().isBlank()) {
                predicates.add(
                        cb.like(cb.lower(root.get("firstName")),
                                "%" + filter.getFirstName().toLowerCase() + "%")
                );
            }

            if (filter.getMinAge() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("age"), filter.getMinAge()));
            }
            if (filter.getMaxAge() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("age"), filter.getMaxAge()));
            }


            if (filter.getMinGpa() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("gpa"), filter.getMinGpa()));
            }
            if (filter.getMaxGpa() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("gpa"), filter.getMaxGpa()));
            }

            if (filter.getCourseName() != null && !filter.getCourseName().isBlank()) {

                Join<StudentEntity, CourseEntity> courseJoin = root.join("courses", JoinType.LEFT);

                predicates.add(cb.like(cb.lower(courseJoin.get("name")),
                        "%" + filter.getCourseName().toLowerCase() + "%"));
                query.distinct(true);
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
