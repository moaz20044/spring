package com.example.first_all.user;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class auth_controller {

    private final auth_service authService;

    public auth_controller(auth_service authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        return authService.login(request);
    }
}