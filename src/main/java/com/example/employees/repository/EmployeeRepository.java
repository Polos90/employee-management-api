package com.example.employees.repository;

import com.example.employees.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    @Query("select e from Employee e where " +
            "lower(e.firstName) like lower(concat('%', :name, '%')) or " +
            "lower(coalesce(e.middleName, '')) like lower(concat('%', :name, '%')) or " +
            "lower(e.paternalSurname) like lower(concat('%', :name, '%')) or " +
            "lower(coalesce(e.maternalSurname, '')) like lower(concat('%', :name, '%'))")
    List<Employee> searchByName(@Param("name") String name);
}
