package com.example.employee_management.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.employee_management.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);

    List<Employee> findByDepartmentIgnoreCase(String department);
}
    

