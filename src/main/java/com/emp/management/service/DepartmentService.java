package com.emp.management.service;

import com.emp.management.dto.DepartmentDTO;
import com.emp.management.dto.ResponseEnvelope;


import java.util.List;

public interface DepartmentService {

    ResponseEnvelope<DepartmentDTO> createDepartment(DepartmentDTO dto);

    ResponseEnvelope<List<DepartmentDTO>> getAllDepartments();

    ResponseEnvelope<DepartmentDTO> getDepartment(Long id);

    ResponseEnvelope<String> deleteDepartment(Long id);
}