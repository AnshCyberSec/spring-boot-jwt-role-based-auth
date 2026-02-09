package com.example.jwtsecurity.controller;

import com.example.jwtsecurity.dto.request.RegisterRequest;
import com.example.jwtsecurity.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final AuthService authService;
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/create")
    public String createAdmin(@RequestBody RegisterRequest request) {

        authService.createAdmin(request);
        return "Admin created successfully";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/hello")
    public String hello(){
        return "Hello ADMIN";
    }
}
