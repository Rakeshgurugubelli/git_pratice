package com.rakesh.employeemanagement.employee;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record EmployeeRequest(
        @NotBlank(message = "Name is required") String name,
        @NotBlank(message = "Email is required")
        @Email(message = "Enter a valid email address") String email,
        @NotBlank(message = "Department is required") String department
) {
}
