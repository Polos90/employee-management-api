package com.example.employees.dto;

import com.example.employees.constants.EmployeeConstants;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.Instant;
import java.time.LocalDate;

public record EmployeeResponse(
        Long id,
        String firstName,
        String middleName,
        String paternalSurname,
        String maternalSurname,
        Integer age,
        String sex,
        @JsonFormat(pattern = EmployeeConstants.DATE_FORMAT) LocalDate birthDate,
        String position,
        Instant createdAt,
        Boolean active
) { }
