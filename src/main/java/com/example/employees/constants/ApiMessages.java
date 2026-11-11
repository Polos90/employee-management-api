package com.example.employees.constants;

public final class ApiMessages {
    public static final String EMPLOYEE_NOT_FOUND = "Employee not found with id: %s";
    public static final String AT_LEAST_ONE_EMPLOYEE = "At least one employee must be provided.";
    public static final String SEARCH_NAME_REQUIRED = "Search name must not be empty.";
    public static final String VALIDATION_FAILED = "Validation failed";
    public static final String BAD_REQUEST = "Bad Request";
    public static final String NOT_FOUND = "Not Found";
    public static final String INVALID_BODY = "Request body is invalid. Check the JSON fields and date format.";

    private ApiMessages() { }
}
