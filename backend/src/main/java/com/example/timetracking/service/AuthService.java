package com.example.timetracking.service;

import com.example.timetracking.dto.LoginRequest;
import com.example.timetracking.dto.LoginResponse;
import com.example.timetracking.model.Employee;
import com.example.timetracking.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final EmployeeRepository employeeRepository;

    public LoginResponse login(LoginRequest request) {
        Employee employee = employeeRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Credenciais inválidas"));

        if (!employee.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Credenciais inválidas");
        }

        return LoginResponse.builder()
                .id(employee.getId())
                .name(employee.getName())
                .email(employee.getEmail())
                .token("mock-token-" + UUID.randomUUID())
                .role(employee.getRole().name())
                .build();
    }
}
