package com.example.employee_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.employee_management.dto.EmployeeRequest;
import com.example.employee_management.dto.EmployeeResponse;
import com.example.employee_management.entity.Employee;
import com.example.employee_management.exception.DuplicateEmailException;
import com.example.employee_management.exception.ResourceNotFoundException;
import com.example.employee_management.repository.EmployeeRepository;

import org.springframework.transaction.annotation.Transactional;
@Service
@Transactional 
public class EmployeeService {
    private final EmployeeRepository repository; //once set it can never be changed, type name

    public EmployeeService(EmployeeRepository repository){ //constructor that asks for a repo
        this.repository=repository; //stores repo in the field
    }

    //converting the request to entity.
    private Employee toEntity(EmployeeRequest request){
        return new Employee(
            request.firstName(),
            request.lastName(),
            request.email(),
            request.department(),
            request.salary(),
            request.hireDate()
        );
    }
    
    private EmployeeResponse toResponse(Employee employee){
        return new EmployeeResponse(
            employee.getId(),
            employee.getFirstName(),
            employee.getLastName(),
            employee.getEmail(),
            employee.getDepartment(),
            employee.getSalary(),
            employee.getHireDate());
        
    }

    //The helper read methods..

    private Employee findOrThrow(Long id){
        return repository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee not found with id " +id));
    }
    
    public EmployeeResponse getById(Long id){
        return toResponse(findOrThrow(id));
    }

    public List<EmployeeResponse> getAll(String department){
        List<Employee> employees;
        if(department==null || department.isBlank()){
            employees=repository.findAll();

        } else{
            employees=repository.findByDepartmentIgnoreCase(department);
        }
        return employees.stream().map(this::toResponse).toList();
    }
    
    //create method

    public EmployeeResponse create(EmployeeRequest request){
        if(repository.existsByEmail(request.email())){
            throw new DuplicateEmailException(request.email());
        }
        Employee saved= repository.save(toEntity(request));
        return toResponse(saved);
    }

    //update method

    public EmployeeResponse update(Long id, EmployeeRequest request){
        Employee employee =findOrThrow(id);

        boolean emailChanged=!employee.getEmail().equalsIgnoreCase(request.email());
        if (emailChanged && repository.existsByEmail(request.email())){
            throw new DuplicateEmailException(request.email());
        }

        employee.setFirstName(request.firstName());
        employee.setLastName(request.lastName());
        employee.setEmail(request.email());
        employee.setDepartment(request.department());
        employee.setSalary(request.salary());
        employee.setHireDate(request.hireDate());

        return toResponse(repository.save(employee));

    }

    //delete method

    public void delete(Long id){
        Employee employee=findOrThrow(id);
        repository.delete(employee);
    }


}
