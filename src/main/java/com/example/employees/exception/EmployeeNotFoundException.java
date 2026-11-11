package com.example.employees.exception;

import com.example.employees.constants.ApiMessages;

public class EmployeeNotFoundException extends RuntimeException {
    public EmployeeNotFoundException(Long id) {
        super(String.format(ApiMessages.EMPLOYEE_NOT_FOUND, id));
    }
}
