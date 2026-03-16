package com.emp.management.service;

import com.emp.management.dto.ResponseEnvelope;
import com.emp.management.dto.SalaryDTO;


import java.util.List;

public interface SalaryService {

    ResponseEnvelope<SalaryDTO> addSalary(SalaryDTO dto);

    ResponseEnvelope<List<SalaryDTO>> getEmployeeSalaries(Long employeeId);
}