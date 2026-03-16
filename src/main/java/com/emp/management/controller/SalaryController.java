package com.emp.management.controller;

import com.emp.management.dto.ResponseEnvelope;
import com.emp.management.dto.SalaryDTO;

import com.emp.management.service.SalaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/salaries")
@RequiredArgsConstructor
public class SalaryController {

    private final SalaryService service;

    @PostMapping
    public ResponseEnvelope<SalaryDTO> addSalary(@RequestBody SalaryDTO dto) {
        return service.addSalary(dto);
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEnvelope<List<SalaryDTO>> getEmployeeSalary(
            @PathVariable Long employeeId) {

        return service.getEmployeeSalaries(employeeId);
    }
}