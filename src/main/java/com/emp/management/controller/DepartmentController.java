package com.emp.management.controller;

import com.emp.management.dto.DepartmentDTO;
import com.emp.management.dto.ResponseEnvelope;
import com.emp.management.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService service;

    @PostMapping
    public ResponseEnvelope<DepartmentDTO> createDepartment(
            @RequestBody DepartmentDTO dto) {
        return service.createDepartment(dto);
    }

    @GetMapping
    public ResponseEnvelope<List<DepartmentDTO>> getAllDepartments() {
        return service.getAllDepartments();
    }

    @GetMapping("/{id}")
    public ResponseEnvelope<DepartmentDTO> getDepartment(
            @PathVariable Long id) {
        return service.getDepartment(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEnvelope<String> deleteDepartment(
            @PathVariable Long id) {
        return service.deleteDepartment(id);
    }
}