package com.emp.management.dto;

import lombok.*;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {

    private Long id;

    private String name;
    private String email;
    private String designation;

    private Long departmentId;
    private String departmentName;

    private List<ProjectDTO> projects;

    private ProfileDTO profile;

    private List<SalaryDTO> salaries;
}