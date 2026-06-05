package com.secureapi.app.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/public/hello")
    public String publicAccess() {
        return "Hello! This is a PUBLIC endpoint - no login needed!";
    }

    @GetMapping("/user/profile")
    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    public String userAccess() {
        return "Hello User! You are authenticated!";
    }

    @GetMapping("/admin/dashboard")
    @PreAuthorize("hasRole('ADMIN')")
    public String adminAccess() {
        return "Hello Admin! Welcome to the dashboard!";
    }
}