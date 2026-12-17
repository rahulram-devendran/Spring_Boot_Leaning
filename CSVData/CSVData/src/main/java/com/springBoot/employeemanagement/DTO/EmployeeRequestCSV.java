package com.springBoot.employeemanagement.DTO;

import com.opencsv.bean.CsvBindByName;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class EmployeeRequestCSV{
        @CsvBindByName
        @NotBlank(message = "First Name Required")
        String firstName;

        @CsvBindByName
        @NotBlank(message = "Last Name Required")
        String lastName;

        @CsvBindByName
        @NotBlank(message = "Email Required")
        @Email(message = "Invalid Email Format")
        String email;

        @CsvBindByName
        String department;

        @CsvBindByName
        String designation;

        @CsvBindByName
        @PositiveOrZero(message = "Salary Must be Positive")
        BigDecimal salary;

        @CsvBindByName
        LocalDate joiningDate;

        @CsvBindByName
        Boolean active;
}
