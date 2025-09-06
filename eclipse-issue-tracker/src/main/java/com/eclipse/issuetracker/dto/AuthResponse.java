package com.eclipse.issuetracker.dto;

import com.eclipse.issuetracker.model.UserRole;
import lombok.Data;

@Data
public class AuthResponse {
    private String token;
    private Long userId;
    private String username;
    private UserRole role;

    public AuthResponse(String token, Long userId, String username, UserRole role) { // Fixed parameter name
        this.token = token;
        this.userId = userId;
        this.username = username;
        this.role = role; // Fixed assignment
    }
}