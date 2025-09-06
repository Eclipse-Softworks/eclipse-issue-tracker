package com.eclipse.issuetracker.service;

import com.eclipse.issuetracker.dto.AuthRequest;
import com.eclipse.issuetracker.dto.AuthResponse;

public interface AuthService {
    AuthResponse authenticate(AuthRequest authRequest);
}