package com.example.employees.service;

import com.example.employees.constants.ApiMessages;
import com.example.employees.dto.EmployeeCreateRequest;
import com.example.employees.dto.EmployeeResponse;
import com.example.employees.dto.EmployeeUpdateRequest;
import com.example.employees.entity.Employee;
import com.example.employees.exception.EmployeeNotFoundException;
import com.example.employees.mapper.EmployeeMapper;
import com.example.employees.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {
    @Mock private EmployeeRepository repository;
    @Mock private EmployeeMapper mapper;
    @InjectMocks private EmployeeService service;

    @Test
    void findAllShouldReturnMappedEmployees() {
        Employee employee = new Employee();
        EmployeeResponse response = response();
        when(repository.findAll()).thenReturn(List.of(employee));
        when(mapper.toResponse(employee)).thenReturn(response);

        assertEquals(List.of(response), service.findAll());
        verify(repository).findAll();
    }

    @Test
    void findByIdShouldReturnEmployeeWhenItExists() {
        Employee employee = new Employee();
        EmployeeResponse response = response();
        when(repository.findById(10L)).thenReturn(Optional.of(employee));
        when(mapper.toResponse(employee)).thenReturn(response);

        assertSame(response, service.findById(10L));
        verify(repository).findById(10L);
    }

    @Test
    void findByIdShouldThrowWhenEmployeeDoesNotExist() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(EmployeeNotFoundException.class, () -> service.findById(99L));
        verifyNoInteractions(mapper);
    }

    @Test
    void createAllShouldPersistAndReturnEmployees() {
        EmployeeCreateRequest request = createRequest();
        Employee employee = new Employee();
        Employee saved = new Employee();
        EmployeeResponse response = response();
        when(mapper.toEntity(request)).thenReturn(employee);
        when(repository.saveAll(List.of(employee))).thenReturn(List.of(saved));
        when(mapper.toResponse(saved)).thenReturn(response);

        assertEquals(List.of(response), service.createAll(List.of(request)));
        verify(repository).saveAll(List.of(employee));
    }

    @Test
    void createAllShouldRejectNullOrEmptyList() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> service.createAll(List.of()));
        assertEquals(ApiMessages.AT_LEAST_ONE_EMPLOYEE, exception.getMessage());
        assertThrows(IllegalArgumentException.class, () -> service.createAll(null));
        verifyNoInteractions(repository);
    }

    @Test
    void updateShouldModifyExistingEmployee() {
        Employee employee = new Employee();
        EmployeeResponse response = response();
        EmployeeUpdateRequest request = new EmployeeUpdateRequest("Updated", null, null, null,
                null, null, null, null, null);
        when(repository.findById(1L)).thenReturn(Optional.of(employee));
        when(repository.save(employee)).thenReturn(employee);
        when(mapper.toResponse(employee)).thenReturn(response);

        assertSame(response, service.update(1L, request));
        verify(mapper).updateEntity(employee, request);
        verify(repository).save(employee);
    }

    @Test
    void deleteShouldRemoveExistingEmployee() {
        Employee employee = new Employee();
        when(repository.findById(1L)).thenReturn(Optional.of(employee));
        service.delete(1L);
        verify(repository).delete(employee);
    }

    @Test
    void searchShouldTrimNameAndMapResults() {
        Employee employee = new Employee();
        EmployeeResponse response = response();
        when(repository.searchByName("Ana")).thenReturn(List.of(employee));
        when(mapper.toResponse(employee)).thenReturn(response);

        assertEquals(List.of(response), service.searchByName(" Ana "));
        verify(repository).searchByName("Ana");
    }

    @Test
    void searchShouldRejectBlankName() {
        assertThrows(IllegalArgumentException.class, () -> service.searchByName("  "));
        verifyNoInteractions(repository);
    }

    private EmployeeResponse response() {
        return new EmployeeResponse(1L, "Ana", null, "Lopez", null, 30, "F",
                LocalDate.of(1996, 1, 10), "Developer", null, true);
    }

    private EmployeeCreateRequest createRequest() {
        return new EmployeeCreateRequest("Ana", null, "Lopez", null, 30, "F",
                LocalDate.of(1996, 1, 10), "Developer", true);
    }
}
