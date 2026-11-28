package com.example.employee_management.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record EmployeeRequest(
    @NotBlank(message ="First name is required")
    @Size(max=50, message="First name must be at most 50 characters")
    String firstName,

    @NotBlank(message="Last name is required")
    @Size(max=50, message="Last name must be at most 50 characters")
    String lastName,

    @NotBlank(message="Email is required")
    @Email(message="Email must be valid") 
    String email,

    @NotBlank(message="Department is required")
    String department,

    @NotNull(message="Salary is required")
    @Positive(message="Salary must be greater than 0")
    BigDecimal salary,

    @NotNull(message="Hire Date is required")
    @PastOrPresent(message="Hire date cannot be in the future")
    LocalDate hireDate
){
}
