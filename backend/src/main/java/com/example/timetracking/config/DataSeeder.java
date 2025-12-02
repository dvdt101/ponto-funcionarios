package com.example.timetracking.config;

import com.example.timetracking.model.Employee;
import com.example.timetracking.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.timetracking.model.Role;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;

    @Override
    public void run(String... args) throws Exception {
        if (employeeRepository.count() == 0) {
            // Create Admin
            employeeRepository.save(Employee.builder()
                    .name("Admin User")
                    .email("admin@exemplo.com")
                    .password("admin123")
                    .role(Role.ADMIN)
                    .build());

            // Create Employee
            employeeRepository.save(Employee.builder()
                    .name("Funcionário Exemplo")
                    .email("func@exemplo.com")
                    .password("func123")
                    .role(Role.EMPLOYEE)
                    .build());

            System.out.println("Default users created: admin@exemplo.com / admin123, func@exemplo.com / func123");
        }
    }
}
