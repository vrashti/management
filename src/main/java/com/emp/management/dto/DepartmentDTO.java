package com.emp.management.dto;

import com.emp.management.enums.DepartmentType;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentDTO {

    private Long id;

    private DepartmentType departmentName;
}