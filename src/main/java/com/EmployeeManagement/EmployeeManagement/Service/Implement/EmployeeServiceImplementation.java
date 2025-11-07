package com.EmployeeManagement.EmployeeManagement.Service.Implement;

import com.EmployeeManagement.EmployeeManagement.Model.Employee;
import com.EmployeeManagement.EmployeeManagement.Repository.EmployeeRepository;
import com.EmployeeManagement.EmployeeManagement.Service.EmployeeService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class EmployeeServiceImplementation implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;
    public EmployeeServiceImplementation(EmployeeRepository employeeRepository, PasswordEncoder passwordEncoder) {
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Employee registration(Employee employee) {
        var find = employeeRepository.findByEmail(employee.getEmail());
        if (!find.isPresent()) {
            employee.setPassword(passwordEncoder.encode(employee.getPassword()));
            return employeeRepository.save(employee);
        }
        throw new RuntimeException("Employee Already Exists");
    }

    @Override
    public Optional<Employee> findByEmail(String email) {
        return employeeRepository.findByEmail(email);
    }

    @Override
    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }
}
