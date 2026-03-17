package com.emp.management.service.impl;

import com.emp.management.dto.*;
import com.emp.management.entity.*;
import com.emp.management.enums.SalaryMonth;
import com.emp.management.repository.*;
import com.emp.management.service.EmployeeService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final ProjectRepository projectRepository;
    private final SalaryRepository salaryRepository;

    @Override
    public ResponseEnvelope<EmployeeDTO> createEmployee(EmployeeDTO dto) {
        Department department = null;
        if (dto.getDepartmentId() != null) {
            department = departmentRepository.findById(dto.getDepartmentId()).orElse(null);
        }
        if (department == null && dto.getDepartmentName() != null) {
            department = new Department();
            department.setDepartmentName(dto.getDepartmentName());
            department = departmentRepository.save(department);
        }
        Profile profile = null;
        if (dto.getProfile() != null) {
            profile = new Profile();
            profile.setAddress(dto.getProfile().getAddress());
            profile.setPhone(dto.getProfile().getPhone());
            profile.setGender(dto.getProfile().getGender());
            profile.setDob(dto.getProfile().getDob());
        }
        Employee emp = new Employee();
        emp.setName(dto.getName());
        emp.setEmail(dto.getEmail());
        emp.setDesignation(dto.getDesignation());
        emp.setDepartment(department);
        emp.setProfile(profile);
        List<Project> projectList = null;
        if (dto.getProjects() != null && !dto.getProjects().isEmpty()) {
            projectList = dto.getProjects().stream().map(p -> {
                if (p.getId() != null) {
                    return projectRepository.findById(p.getId()).orElse(null);
                }
                Project project = new Project();
                project.setProjectName(p.getProjectName());
                return projectRepository.save(project);
            }).toList();
        }

        emp.setProjects(projectList);
        Employee savedEmployee = employeeRepository.save(emp);
        if (dto.getSalaries() != null && !dto.getSalaries().isEmpty()) {
            List<Salary> salaryList = dto.getSalaries().stream().map(s -> {
                Salary salary = new Salary();
                salary.setAmount(s.getAmount());
                salary.setMonth(String.valueOf(s.getMonth()));
                salary.setEmployee(savedEmployee);
                return salary;
            }).toList();
            salaryRepository.saveAll(salaryList);
        }
        dto.setId(savedEmployee.getId());
        return ResponseEnvelope.<EmployeeDTO>builder().data(dto).message("Employee created successfully").status(200).build();
    }

    @Override
    public ResponseEnvelope<EmployeeDTO> getEmployee(Long id) {
        Employee emp = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
        ProfileDTO profileDTO = null;
        if (emp.getProfile() != null) {
            profileDTO = ProfileDTO.builder().address(emp.getProfile().getAddress()).phone(emp.getProfile().getPhone()).gender(emp.getProfile().getGender()).dob(emp.getProfile().getDob()).build();
        }
        List<ProjectDTO> projectDTOList = null;
        if (emp.getProjects() != null && !emp.getProjects().isEmpty()) {
            projectDTOList = emp.getProjects().stream().map(p -> ProjectDTO.builder().id(p.getId()).projectName(p.getProjectName()).build()).toList();
        }
        List<SalaryDTO> salaryDTOList = null;
        if (emp.getSalaries() != null && !emp.getSalaries().isEmpty()) {
            salaryDTOList = emp.getSalaries().stream().map(s -> SalaryDTO.builder().id(s.getId()).amount(s.getAmount()).month(SalaryMonth.valueOf(s.getMonth())).employeeId(emp.getId()).build()).toList();
        }
        EmployeeDTO dto = EmployeeDTO.builder().id(emp.getId()).name(emp.getName()).email(emp.getEmail()).designation(emp.getDesignation()).departmentId(emp.getDepartment().getId()).departmentName(emp.getDepartment().getDepartmentName()).profile(profileDTO).projects(projectDTOList).salaries(salaryDTOList).build();
        return ResponseEnvelope.<EmployeeDTO>builder().data(dto).message("Employee fetched successfully").status(200).build();
    }

    @Override
    public ResponseEnvelope<Page<EmployeeDTO>> getAllEmployees(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());
        Page<Employee> employeePage = employeeRepository.findAll(pageable);
        Page<EmployeeDTO> dtoPage = employeePage.map(emp -> {
            ProfileDTO profileDTO = null;
            if (emp.getProfile() != null) {
                profileDTO = ProfileDTO.builder().address(emp.getProfile().getAddress()).phone(emp.getProfile().getPhone()).gender(emp.getProfile().getGender()).dob(emp.getProfile().getDob()).build();
            }
            List<ProjectDTO> projectDTOList = null;
            if (emp.getProjects() != null && !emp.getProjects().isEmpty()) {
                projectDTOList = emp.getProjects().stream().map(p -> ProjectDTO.builder().id(p.getId()).projectName(p.getProjectName()).build()).toList();
            }
            List<SalaryDTO> salaryDTOList = null;
            if (emp.getSalaries() != null && !emp.getSalaries().isEmpty()) {
                salaryDTOList = emp.getSalaries().stream().map(s -> SalaryDTO.builder().id(s.getId()).amount(s.getAmount()).month(SalaryMonth.valueOf(s.getMonth())).employeeId(emp.getId()).build()).toList();
            }
            return EmployeeDTO.builder().id(emp.getId()).name(emp.getName()).email(emp.getEmail()).designation(emp.getDesignation()).departmentId(emp.getDepartment().getId()).departmentName(emp.getDepartment().getDepartmentName()).profile(profileDTO).projects(projectDTOList).salaries(salaryDTOList).build();
        });
        return ResponseEnvelope.<Page<EmployeeDTO>>builder().data(dtoPage).message("Employees fetched successfully").status(200).build();
    }

    @Override
    @Transactional
    public ResponseEnvelope<EmployeeDTO> updateEmployee(Long id, EmployeeDTO dto) {
        Employee emp = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
        emp.setName(dto.getName());
        emp.setEmail(dto.getEmail());
        emp.setDesignation(dto.getDesignation());
        if (dto.getDepartmentId() != null) {
            Department department = departmentRepository.findById(dto.getDepartmentId()).orElseThrow(() -> new RuntimeException("Department not found"));
            emp.setDepartment(department);
        }
        if (dto.getProfile() != null) {
            Profile profile = emp.getProfile();
            if (profile == null) {
                profile = new Profile();
            }

            profile.setAddress(dto.getProfile().getAddress());
            profile.setPhone(dto.getProfile().getPhone());
            profile.setGender(dto.getProfile().getGender());
            profile.setDob(dto.getProfile().getDob());
            emp.setProfile(profile);
        }
        if (dto.getProjects() != null && !dto.getProjects().isEmpty()) {
            List<Project> projects = dto.getProjects().stream().map(p -> projectRepository.findById(p.getId()).orElseThrow(() -> new RuntimeException("Project not found"))).toList();
            emp.setProjects(projects);
        }
        if (dto.getSalaries() != null && !dto.getSalaries().isEmpty()) {
            List<Salary> salaries = dto.getSalaries().stream().map(s -> {
                Salary salary = new Salary();
                if (s.getId() != null) {
                    salary = salaryRepository.findById(s.getId()).orElse(new Salary());
                }
                salary.setAmount(s.getAmount());
                salary.setMonth(String.valueOf(s.getMonth()));
                salary.setEmployee(emp);
                return salary;
            }).toList();
            salaryRepository.saveAll(salaries);
        }
        Employee updatedEmployee = employeeRepository.save(emp);
        dto.setId(updatedEmployee.getId());
        return ResponseEnvelope.<EmployeeDTO>builder().data(dto).message("Employee updated successfully").status(200).build();
    }

    @Override
    @Transactional
    public ResponseEnvelope<String> deleteEmployee(Long id) {
        Employee emp = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
        employeeRepository.delete(emp);
        return ResponseEnvelope.<String>builder().data("Deleted").message("Employee deleted successfully").status(200).build();
    }
}