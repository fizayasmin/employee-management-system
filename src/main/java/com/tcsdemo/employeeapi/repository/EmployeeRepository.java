package com.tcsdemo.employeeapi.repository;

import com.tcsdemo.employeeapi.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository layer - handles all database operations.
 * By extending JpaRepository, we get save(), findById(), findAll(),
 * deleteById(), etc. for free — no SQL needed for basic CRUD.
 *
 * We only need to declare custom queries here (Spring Data JPA
 * generates the implementation automatically from the method name).
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Custom finder - Spring auto-generates the query from the method name
    List<Employee> findByDepartment(String department);
}
