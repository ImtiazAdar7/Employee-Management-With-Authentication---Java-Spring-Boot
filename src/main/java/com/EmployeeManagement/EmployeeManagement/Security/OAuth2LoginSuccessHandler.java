package com.EmployeeManagement.EmployeeManagement.Security;

import com.EmployeeManagement.EmployeeManagement.Model.Employee;
import com.EmployeeManagement.EmployeeManagement.Repository.EmployeeRepository;
import com.EmployeeManagement.EmployeeManagement.Security.JwtUtil;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Optional;

@Component
public class OAuth2LoginSuccessHandler implements AuthenticationSuccessHandler {

    private final EmployeeRepository employeeRepository;
    private final JwtUtil jwtUtil;

    public OAuth2LoginSuccessHandler(EmployeeRepository employeeRepository, JwtUtil jwtUtil) {
        this.employeeRepository = employeeRepository;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException {

        OAuth2User oauthUser = (OAuth2User) authentication.getPrincipal();
        String email = oauthUser.getAttribute("email");
        String name = oauthUser.getAttribute("name");

        // Create employee if not exist
        Optional<Employee> existing = employeeRepository.findByEmail(email);
        if(existing.isEmpty()) {
            Employee e = new Employee();
            e.setEmail(email);
            e.setName(name);
            e.setPassword(""); // empty for OAuth
            employeeRepository.save(e);
        }

        // Generate JWT
        String token = jwtUtil.generateToken(email);

        // Redirect to profile page with JWT in query param
        response.sendRedirect("/profile?token=" + token);
    }
}
