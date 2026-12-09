package com.springBoot.employeemanagement.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EmployeeRequest(
        @NotBlank(message = "First Name Required")
        String firstName,
        @NotBlank(message = "Last Name Required")
        String lastName,
        @NotBlank(message = "Email Required")
        @Email(message = "Invalid Email Format")
        String email,
        String department,
        String designation,
        @PositiveOrZero(message = "Salary Must be Positive")
        BigDecimal salary,
        LocalDate joiningDate,
        Boolean active
){}
