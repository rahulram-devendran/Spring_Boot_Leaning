package com.springBoot.employeemanagement.Repository;

import com.springBoot.employeemanagement.Entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {
    Page<Employee> findByDepartmentIgnoreCase(String department,Pageable pageable);

    Page<Employee> findBySalaryGreaterThanEqual(BigDecimal salary,Pageable pageable);

    Page<Employee> findByDepartmentIgnoreCaseAndSalaryGreaterThanEqual(
            String department,
            BigDecimal salary,
            Pageable pageable
    );
}
