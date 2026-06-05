package com.example.studentmanagementapi.service.impl;

import com.example.studentmanagementapi.dto.StudentFilterRequest;
import com.example.studentmanagementapi.dto.StudentRequestDTO;
import com.example.studentmanagementapi.dto.response.StudentResponseDTO;
import com.example.studentmanagementapi.entity.StudentEntity;
import com.example.studentmanagementapi.mapper.StudentMapper;
import com.example.studentmanagementapi.repository.StudentRepository;
import com.example.studentmanagementapi.service.StudentService;
import com.example.studentmanagementapi.service.specification.StudentSpecification;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Slf4j
@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    @Override
    public void createStudent(StudentRequestDTO request) {
        log.debug("create() çağırıldı: firstName={}, email={}",
                request.getFirstName(), request.getEmail());

        StudentEntity entity = studentMapper.toEntity(request);
        studentRepository.save(entity);

        log.info("Student yaradıldı: email={}", request.getEmail());
    }

    @Override
    public void updateStudent(StudentRequestDTO request) {
        log.debug("update() çağırıldı: id={}", request.getId());

        StudentEntity entity = studentMapper.toEntity(request);
        studentRepository.save(entity);

        log.info("Student yeniləndi: id={}", request.getId());
    }

    @Override
    public Page<StudentResponseDTO> filter(StudentFilterRequest filterRequest, int page, int size) {
        log.debug("filter() çağırıldı: firstName={}, minAge={}, maxAge={}, " +
                        "minGpa={}, maxGpa={}, courseName={}, page={}, size={}",
                filterRequest.getFirstName(), filterRequest.getMinAge(),
                filterRequest.getMaxAge(), filterRequest.getMinGpa(),
                filterRequest.getMaxGpa(), filterRequest.getCourseName(),
                page, size);

        Pageable pageable = PageRequest.of(page, size);

        Page<StudentEntity> entityPage = studentRepository.findAll(
                StudentSpecification.filter(filterRequest), pageable);

        Page<StudentResponseDTO> responsePage = entityPage.map(studentMapper::toResponse);

        log.info("filter() nəticəsi: totalElements={}, totalPages={}, currentPage={}",
                responsePage.getTotalElements(),
                responsePage.getTotalPages(),
                page);

        return responsePage;
    }
}
