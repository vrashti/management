package com.emp.management.repository;

import com.emp.management.dto.EmployeeDTO;
import com.emp.management.dto.ResponseEnvelope;
import com.emp.management.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}