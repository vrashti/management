package com.emp.management.service;

import com.emp.management.dto.EmployeeDTO;
import com.emp.management.dto.ResponseEnvelope;
import org.springframework.data.domain.Page;



public interface EmployeeService {

    ResponseEnvelope<EmployeeDTO> createEmployee(EmployeeDTO dto);

    ResponseEnvelope<EmployeeDTO> getEmployee(Long id);

    public ResponseEnvelope<Page<EmployeeDTO>> getAllEmployees(int page, int size, String sortBy);


    ResponseEnvelope<EmployeeDTO> updateEmployee(Long id, EmployeeDTO dto);

    ResponseEnvelope<String> deleteEmployee(Long id);
}