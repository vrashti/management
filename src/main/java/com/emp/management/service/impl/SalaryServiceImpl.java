package com.emp.management.service.impl;

import com.emp.management.dto.ResponseEnvelope;
import com.emp.management.dto.SalaryDTO;
import com.emp.management.entity.Employee;
import com.emp.management.entity.Salary;
import com.emp.management.repository.EmployeeRepository;
import com.emp.management.repository.SalaryRepository;
import com.emp.management.service.SalaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SalaryServiceImpl implements SalaryService {

    private final SalaryRepository salaryRepository;
    private final EmployeeRepository employeeRepository;

    @Override
    public ResponseEnvelope<SalaryDTO> addSalary(SalaryDTO dto) {

        Employee emp = employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Salary salary = new Salary();
        salary.setAmount(dto.getAmount());
        salary.setMonth(dto.getMonth().name());
        salary.setEmployee(emp);

        Salary saved = salaryRepository.save(salary);

        dto.setId(saved.getId());

        return ResponseEnvelope.<SalaryDTO>builder()
                .data(dto)
                .message("Salary added successfully")
                .status(200)
                .build();
    }

    @Override
    public ResponseEnvelope<List<SalaryDTO>> getEmployeeSalaries(Long employeeId) {

        List<SalaryDTO> list = salaryRepository.findAll()
                .stream()
                .filter(s -> s.getEmployee().getId().equals(employeeId))
                .map(s -> SalaryDTO.builder()
                        .id(s.getId())
                        .amount(s.getAmount())
                        .build())
                .collect(Collectors.toList());

        return ResponseEnvelope.<List<SalaryDTO>>builder()
                .data(list)
                .message("Salary records fetched")
                .status(200)
                .build();
    }
}