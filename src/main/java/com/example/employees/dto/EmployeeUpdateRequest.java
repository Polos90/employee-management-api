package com.example.employees.dto;

import com.example.employees.constants.EmployeeConstants;
import com.fasterxml.jackson.annotation.JsonFormat;

import javax.validation.constraints.*;
import java.time.LocalDate;

/** Nullable fields are intentionally optional because this endpoint supports partial updates. */
public record EmployeeUpdateRequest(
        @Size(min = 1, max = EmployeeConstants.FIRST_NAME_MAX_LENGTH) String firstName,
        @Size(max = EmployeeConstants.MIDDLE_NAME_MAX_LENGTH) String middleName,
        @Size(min = 1, max = EmployeeConstants.SURNAME_MAX_LENGTH) String paternalSurname,
        @Size(max = EmployeeConstants.SURNAME_MAX_LENGTH) String maternalSurname,
        @Min(EmployeeConstants.MIN_AGE) @Max(EmployeeConstants.MAX_AGE) Integer age,
        @Size(min = 1, max = EmployeeConstants.SEX_MAX_LENGTH) String sex,
        @JsonFormat(pattern = EmployeeConstants.DATE_FORMAT) LocalDate birthDate,
        @Size(min = 1, max = EmployeeConstants.POSITION_MAX_LENGTH) String position,
        Boolean active
) { }
