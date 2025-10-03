package com.opl.controller;


import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TestController {

    // Secured via URL pattern in SecurityConfig: .requestMatchers("/api/customer/**").hasAnyRole("CUSTOMER", "ADMIN")
        @GetMapping("/user/balance")
    public String getCustomerBalance() {
        return "Customer: Your balance is $1,000.00";
    }

    // Secured via URL pattern in SecurityConfig: .requestMatchers("/api/admin/**").hasRole("ADMIN")
    @GetMapping("/admin/users")
    public String listAllUsers() {
        return "Admin: Listing all users and their details.";
    }

    // Secured via Method Security (requires @EnableMethodSecurity on SecurityConfig)
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/secured-by-method")
    public String securedByMethodAnnotation() {
        return "This is accessible only to ADMIN via @PreAuthorize.";
    }
}
