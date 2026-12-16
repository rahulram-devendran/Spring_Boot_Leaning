package com.springBoot.employeemanagement.Mapper;

import com.springBoot.employeemanagement.DTO.EmployeeRequest;
import com.springBoot.employeemanagement.DTO.EmployeeResponse;
import com.springBoot.employeemanagement.Entity.Employee;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {
    Employee toEmployee(EmployeeRequest employeeRequest);
    EmployeeResponse toEmployeeResponse(Employee employee);
}
