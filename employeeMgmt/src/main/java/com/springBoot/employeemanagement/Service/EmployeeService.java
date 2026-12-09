package com.springBoot.employeemanagement.Service;

import com.springBoot.employeemanagement.DTO.EmployeeRequest;
import com.springBoot.employeemanagement.DTO.EmployeeResponse;
import com.springBoot.employeemanagement.Entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;

public interface EmployeeService {
    EmployeeResponse createEmployee(EmployeeRequest employeeRequest);
    Page<EmployeeResponse> getAllEmployees(Pageable pageable);
    EmployeeResponse getEmployeeById(Long id);
    String deleteEmployee(Long id);
    EmployeeResponse updateEmployee(Long id, EmployeeRequest employeeRequest);
    Page<EmployeeResponse> searchByDepartment(String department,
                                              Pageable pageable);

    Page<EmployeeResponse> searchBySalary(BigDecimal salary,Pageable pageable);
    Page<EmployeeResponse> searchBySalaryAndDepartment(
            String department,
            BigDecimal salary,
            Pageable pageable
    );
}

