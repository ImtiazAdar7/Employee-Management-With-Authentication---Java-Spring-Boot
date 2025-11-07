package com.EmployeeManagement.EmployeeManagement.Controller;

import com.EmployeeManagement.EmployeeManagement.Model.Employee;
import com.EmployeeManagement.EmployeeManagement.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
public class PageController {
    @Autowired
    private EmployeeService employeeService;
    @GetMapping("/")
    public String demo(){
        return "Imtiaz";
    }
    @GetMapping("/home")
    public String home()
    {
        return "home";
    }
    @GetMapping("/login")
    public String login()
    {
        return "login";
    }
    @GetMapping("/register")
    public String register()
    {
        return "register";
    }
    @GetMapping("/profile")
    public String profile()
    {
        return "profile";
    }
    @GetMapping("/find-by-email")
    public String findByEmail(){
        return "byemail";
    }
    @GetMapping("/employee-list")
    public ResponseEntity<List<Employee>> getEmployeeList(){
        return ResponseEntity.ok(employeeService.findAll());
    }
    @PostMapping("/employee-by-email")
    @ResponseBody
    public ResponseEntity<?> employeeByEmail(@RequestBody Map<String, String> request) {
        String email = request.get("email").trim();
        System.out.println(email);

        var employeeOpt = employeeService.findByEmail(email);
        if (employeeOpt.isPresent()) {
            return ResponseEntity.ok(employeeOpt.get());
        } else {
            return ResponseEntity.status(404)
                    .body(Map.of("message", "Employee Not Found"));
        }
    }
}
