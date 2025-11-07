package com.EmployeeManagement.EmployeeManagement.Controller;

import com.EmployeeManagement.EmployeeManagement.Model.Employee;
import com.EmployeeManagement.EmployeeManagement.Repository.EmployeeRepository;
import com.EmployeeManagement.EmployeeManagement.Security.JwtUtil;
import com.EmployeeManagement.EmployeeManagement.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired private EmployeeService employeeService;
    @Autowired private JwtUtil jwtUtil;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private EmployeeRepository employeeRepository;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Employee employee) {
        employeeService.registration(employee);
        return ResponseEntity.ok(Map.of("message", "User Registered Successfully"));
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String password = request.get("password");
        var emp =  employeeRepository.findByEmail(email).orElse(null);
        if(emp != null &&  passwordEncoder.matches(password, emp.getPassword())) {
            String token = jwtUtil.generateToken(email);
            Map<String, String> response =  new HashMap<>();
            response.put("token", token);
            return ResponseEntity.ok(response);
        }
        throw new RuntimeException("Invalid Credentials");
    }
}