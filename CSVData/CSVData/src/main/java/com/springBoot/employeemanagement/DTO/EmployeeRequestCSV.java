package com.springBoot.employeemanagement.DTO;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvDate;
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
        @CsvBindByName(column = "firstName")
        @NotBlank(message = "First Name Required")
        String firstName;

        @CsvBindByName(column = "lastName")
        @NotBlank(message = "Last Name Required")
        String lastName;

        @CsvBindByName(column = "email")
        @NotBlank(message = "Email Required")
        @Email(message = "Invalid Email Format")
        String email;

        @CsvBindByName(column = "department")
        String department;

        @CsvBindByName(column = "designation")
        String designation;

        @CsvBindByName(column = "salary")
        @PositiveOrZero(message = "Salary Must be Positive")
        BigDecimal salary;

        @CsvBindByName(column = "joiningDate")
        @CsvDate("yyyy-MM-dd")
        LocalDate joiningDate;

        @CsvBindByName(column = "active")
        Boolean active;
}
