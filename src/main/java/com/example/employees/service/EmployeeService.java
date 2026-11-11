package com.example.employees.service;

import com.example.employees.constants.ApiMessages;
import com.example.employees.constants.EmployeeConstants;
import com.example.employees.dto.EmployeeCreateRequest;
import com.example.employees.dto.EmployeeResponse;
import com.example.employees.dto.EmployeeUpdateRequest;
import com.example.employees.entity.Employee;
import com.example.employees.exception.EmployeeNotFoundException;
import com.example.employees.mapper.EmployeeMapper;
import com.example.employees.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository repository;
    private final EmployeeMapper mapper;

    @Transactional(readOnly = true)
    public List<EmployeeResponse> findAll() {
        return repository.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public EmployeeResponse findById(Long id) {
        return mapper.toResponse(getEmployee(id));
    }

    @Transactional
    public List<EmployeeResponse> createAll(List<EmployeeCreateRequest> requests) {
        if (requests == null || requests.isEmpty()) {
            throw new IllegalArgumentException(ApiMessages.AT_LEAST_ONE_EMPLOYEE);
        }
        List<Employee> employees = requests.stream().map(mapper::toEntity).collect(Collectors.toList());
        return repository.saveAll(employees).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Transactional
    public EmployeeResponse update(Long id, EmployeeUpdateRequest request) {
        Employee employee = getEmployee(id);
        mapper.updateEntity(employee, request);
        return mapper.toResponse(repository.save(employee));
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(getEmployee(id));
    }

    @Transactional(readOnly = true)
    public List<EmployeeResponse> searchByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(ApiMessages.SEARCH_NAME_REQUIRED);
        }
        return repository.searchByName(name.trim()).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    private Employee getEmployee(Long id) {
        return repository.findById(id).orElseThrow(() -> new EmployeeNotFoundException(id));
    }
}
