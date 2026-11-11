package com.example.employees.dto;

import com.example.employees.constants.EmployeeConstants;
import com.fasterxml.jackson.annotation.JsonFormat;

import javax.validation.constraints.*;
import java.time.LocalDate;

public record EmployeeCreateRequest(
        @NotBlank @Size(max = EmployeeConstants.FIRST_NAME_MAX_LENGTH) String firstName,
        @Size(max = EmployeeConstants.MIDDLE_NAME_MAX_LENGTH) String middleName,
        @NotBlank @Size(max = EmployeeConstants.SURNAME_MAX_LENGTH) String paternalSurname,
        @Size(max = EmployeeConstants.SURNAME_MAX_LENGTH) String maternalSurname,
        @NotNull @Min(EmployeeConstants.MIN_AGE) @Max(EmployeeConstants.MAX_AGE) Integer age,
        @NotBlank @Size(max = EmployeeConstants.SEX_MAX_LENGTH) String sex,
        @NotNull @JsonFormat(pattern = EmployeeConstants.DATE_FORMAT) LocalDate birthDate,
        @NotBlank @Size(max = EmployeeConstants.POSITION_MAX_LENGTH) String position,
        Boolean active
) { }
