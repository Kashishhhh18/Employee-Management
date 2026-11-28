package com.example.employee_management.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



@Entity 
@Table(name="employees")
public class Employee{

    @Id  // primarykey
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(nullable =false, length= 50)
    private String firstName;

    @Column(nullable= false, length=50)
    private String lastName;

    @Column(nullable=false, unique=true)
    private String email;

    @Column(nullable=false)
    private String department;

    @Column(nullable=false, precision=12, scale=2)
    private BigDecimal salary;

    @Column(nullable=false)
    private LocalDate hireDate;

    protected Employee(){

    }
    public Employee(String firstName, String lastName, String email,
        String department, BigDecimal salary, LocalDate hireDate
    ){
        this.firstName=firstName;
        this.lastName=lastName;
        this.email=email;
        this.department=department;
        this.salary=salary;
        this.hireDate=hireDate;
    }

    public String getFirstName(){
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public LocalDate getHireDate() {
        return hireDate;
    }
    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }
    public void setFirstName(String firstName){
        this.firstName=firstName;
    }

    public Long getId(){
        return id;
    }
    
    public BigDecimal getSalary(){
        return salary;
    }
    public void setSalary(BigDecimal salary){
        this.salary=salary;
    }




}
