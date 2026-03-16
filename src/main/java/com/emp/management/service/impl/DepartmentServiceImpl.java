package com.emp.management.service.impl;

import com.emp.management.dto.DepartmentDTO;
import com.emp.management.dto.ResponseEnvelope;
import com.emp.management.entity.Department;
import com.emp.management.repository.DepartmentRepository;
import com.emp.management.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository repository;

    @Override
    public ResponseEnvelope<DepartmentDTO> createDepartment(DepartmentDTO dto) {

        Department department = new Department();
        department.setDepartmentName(dto.getDepartmentName().name());

        Department saved = repository.save(department);

        DepartmentDTO response = DepartmentDTO.builder()
                .id(saved.getId())
                .departmentName(dto.getDepartmentName())
                .build();

        return ResponseEnvelope.<DepartmentDTO>builder()
                .data(response)
                .message("Department created successfully")
                .status(200)
                .build();
    }

    @Override
    public ResponseEnvelope<List<DepartmentDTO>> getAllDepartments() {

        List<DepartmentDTO> list = repository.findAll()
                .stream()
                .map(dep -> DepartmentDTO.builder()
                        .id(dep.getId())
                        .departmentName(Enum.valueOf(
                                com.emp.management.enums.DepartmentType.class,
                                dep.getDepartmentName()))
                        .build())
                .collect(Collectors.toList());

        return ResponseEnvelope.<List<DepartmentDTO>>builder()
                .data(list)
                .message("Departments fetched")
                .status(200)
                .build();
    }

    @Override
    public ResponseEnvelope<DepartmentDTO> getDepartment(Long id) {

        Department dep = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        DepartmentDTO dto = DepartmentDTO.builder()
                .id(dep.getId())
                .departmentName(Enum.valueOf(
                        com.emp.management.enums.DepartmentType.class,
                        dep.getDepartmentName()))
                .build();

        return ResponseEnvelope.<DepartmentDTO>builder()
                .data(dto)
                .message("Department fetched")
                .status(200)
                .build();
    }

    @Override
    public ResponseEnvelope<String> deleteDepartment(Long id) {

        repository.deleteById(id);

        return ResponseEnvelope.<String>builder()
                .data("Deleted")
                .message("Department deleted successfully")
                .status(200)
                .build();
    }
}