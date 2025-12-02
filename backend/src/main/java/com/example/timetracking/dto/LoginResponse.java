package com.example.timetracking.dto;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class LoginResponse {
    private UUID id;
    private String name;
    private String email;
    private String token;
    private String role;
}
