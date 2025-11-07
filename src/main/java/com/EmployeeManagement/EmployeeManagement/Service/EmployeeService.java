package com.EmployeeManagement.EmployeeManagement.Service;

import com.EmployeeManagement.EmployeeManagement.Model.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {
    public Employee registration(Employee employee);
    public Optional<Employee> findByEmail(String email);
    public List<Employee> findAll();
}
