    package com.emp.management.dto;

import com.emp.management.enums.SalaryMonth;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SalaryDTO {

    private Long id;

    private double amount;

    private SalaryMonth month;

    private Long employeeId;
}