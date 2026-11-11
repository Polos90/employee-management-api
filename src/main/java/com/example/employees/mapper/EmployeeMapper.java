package com.example.employees.mapper;

import com.example.employees.constants.EmployeeConstants;
import com.example.employees.dto.EmployeeCreateRequest;
import com.example.employees.dto.EmployeeResponse;
import com.example.employees.dto.EmployeeUpdateRequest;
import com.example.employees.entity.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {
    public Employee toEntity(EmployeeCreateRequest request) {
        Employee employee = new Employee();
        employee.setFirstName(request.firstName());
        employee.setMiddleName(request.middleName());
        employee.setPaternalSurname(request.paternalSurname());
        employee.setMaternalSurname(request.maternalSurname());
        employee.setAge(request.age());
        employee.setSex(request.sex());
        employee.setBirthDate(request.birthDate());
        employee.setPosition(request.position());
        employee.setActive(request.active() == null ? EmployeeConstants.DEFAULT_ACTIVE : request.active());
        return employee;
    }

    public void updateEntity(Employee employee, EmployeeUpdateRequest request) {
        if (request.firstName() != null) employee.setFirstName(request.firstName());
        if (request.middleName() != null) employee.setMiddleName(request.middleName());
        if (request.paternalSurname() != null) employee.setPaternalSurname(request.paternalSurname());
        if (request.maternalSurname() != null) employee.setMaternalSurname(request.maternalSurname());
        if (request.age() != null) employee.setAge(request.age());
        if (request.sex() != null) employee.setSex(request.sex());
        if (request.birthDate() != null) employee.setBirthDate(request.birthDate());
        if (request.position() != null) employee.setPosition(request.position());
        if (request.active() != null) employee.setActive(request.active());
    }

    public EmployeeResponse toResponse(Employee employee) {
        return new EmployeeResponse(employee.getId(), employee.getFirstName(), employee.getMiddleName(),
                employee.getPaternalSurname(), employee.getMaternalSurname(), employee.getAge(),
                employee.getSex(), employee.getBirthDate(), employee.getPosition(),
                employee.getCreatedAt(), employee.getActive());
    }
}
