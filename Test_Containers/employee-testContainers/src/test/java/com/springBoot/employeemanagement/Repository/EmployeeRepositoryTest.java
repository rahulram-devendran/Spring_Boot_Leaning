package com.springBoot.employeemanagement.Repository;

import com.springBoot.employeemanagement.Entity.Employee;
import com.springBoot.employeemanagement.Exception.EmployeeNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.AutoConfigureDataJpa;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE
)
public class EmployeeRepositoryTest {

    @Autowired
    EmployeeRepository employeeRepository;

    @Test
    void saveEmployee(){
        Employee employee = Employee.builder()
                .firstName("Arun")
                .lastName("Kumar")
                .email("arun.test@example.com")
                .department("Engineering")
                .designation("Java Developer")
                .salary(BigDecimal.valueOf(50000))
                .active(true)
                .build();

        Employee savedEmployee =
                employeeRepository.save(employee);

        assertNotNull(savedEmployee);
        assertEquals("Arun",savedEmployee.getFirstName());
        assertEquals("arun.test@example.com",savedEmployee.getEmail());
        assertNotNull(savedEmployee.getCreatedAt());
    }

    @Test
    void findEmployeeById() {
        Employee employee = Employee.builder()
                .firstName("Arun")
                .lastName("Kumar")
                .email("arun.test@example.com")
                .department("Engineering")
                .salary(BigDecimal.valueOf(50000))
                .active(true)
                .build();

        Employee savedEmployee = employeeRepository.save(employee);

        Employee testResult = employeeRepository.findById(savedEmployee.getId())
                .orElseThrow(()->
                        new EmployeeNotFoundException(
                                "Employee "+savedEmployee.getId()+" not found"));


        assertNotNull(testResult);
        assertEquals(savedEmployee.getId(),testResult.getId());
        assertEquals("Arun",testResult.getFirstName());
    }
}