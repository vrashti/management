package com.emp.management.controller;
import com.emp.management.dto.EmployeeDTO;
import com.emp.management.dto.ResponseEnvelope;
import com.emp.management.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService service;

    @PostMapping
    public ResponseEnvelope<EmployeeDTO> createEmployee(
            @RequestBody EmployeeDTO dto) {
        return service.createEmployee(dto);
    }

    @GetMapping("/{id}")
    public ResponseEnvelope<EmployeeDTO> getEmployee(
            @PathVariable Long id) {

        return service.getEmployee(id);
    }

    @GetMapping
    public ResponseEnvelope<Page<EmployeeDTO>> getAllEmployees(

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy

    ) {
        return service.getAllEmployees(page, size, sortBy);
    }

    @PutMapping("/{id}")
    public ResponseEnvelope<EmployeeDTO> updateEmployee(
            @PathVariable Long id,
            @RequestBody EmployeeDTO dto) {

        return service.updateEmployee(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEnvelope<String> deleteEmployee(
            @PathVariable Long id) {

        return service.deleteEmployee(id);
    }

}