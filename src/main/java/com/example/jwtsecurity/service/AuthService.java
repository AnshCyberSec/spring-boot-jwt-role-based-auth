package com.example.jwtsecurity.service;

import com.example.jwtsecurity.dto.request.RegisterRequest;
import com.example.jwtsecurity.dto.response.AuthResponse;

public interface AuthService {
    void register(RegisterRequest request);

    AuthResponse login(String username, String password);

    void createAdmin(RegisterRequest request);

}
