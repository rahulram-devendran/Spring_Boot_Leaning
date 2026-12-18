package com.springBoot.employeemanagement.Mapper;

import com.springBoot.employeemanagement.DTO.EmployeeRequest;
import com.springBoot.employeemanagement.DTO.EmployeeRequestCSV;
import com.springBoot.employeemanagement.DTO.EmployeeResponse;
import com.springBoot.employeemanagement.Entity.Employee;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {
    Employee toEmployee(EmployeeRequest employeeRequest);
    Employee toEmployee(EmployeeRequestCSV employeeRequestCSV);
    EmployeeResponse toEmployeeResponse(Employee employee);
}
