package com.example.employees.controller;

import com.example.employees.constants.ApiPaths;
import com.example.employees.dto.EmployeeCreateRequest;
import com.example.employees.dto.EmployeeResponse;
import com.example.employees.dto.EmployeeUpdateRequest;
import com.example.employees.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping(ApiPaths.EMPLOYEES)
@RequiredArgsConstructor
@Validated
@Tag(name = "Employees", description = "Employee management endpoints")
public class EmployeeController {
    private final EmployeeService service;

    @GetMapping
    @Operation(summary = "Get all employees")
    public ResponseEntity<List<EmployeeResponse>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping(ApiPaths.EMPLOYEE_ID)
    @Operation(summary = "Get an employee by ID")
    public ResponseEntity<EmployeeResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    @Operation(summary = "Create one or more employees")
    public ResponseEntity<List<EmployeeResponse>> create(@Valid @RequestBody List<@Valid EmployeeCreateRequest> requests) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createAll(requests));
    }

    @PutMapping(ApiPaths.EMPLOYEE_ID)
    @Operation(summary = "Update all or selected employee fields")
    public ResponseEntity<EmployeeResponse> update(@PathVariable Long id, @Valid @RequestBody EmployeeUpdateRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping(ApiPaths.EMPLOYEE_ID)
    @Operation(summary = "Delete an employee")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(ApiPaths.SEARCH)
    @Operation(summary = "Search employees by partial name")
    public ResponseEntity<List<EmployeeResponse>> search(@RequestParam(ApiPaths.SEARCH_NAME_PARAMETER) String name) {
        return ResponseEntity.ok(service.searchByName(name));
    }
}
