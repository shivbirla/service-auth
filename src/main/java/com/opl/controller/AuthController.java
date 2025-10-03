package com.opl.controller;


import com.opl.request.AuthRequest;
import com.opl.request.AuthResponse;
import com.opl.request.SecurityUserDTO;
import com.opl.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<SecurityUserDTO> addNewUser(@RequestBody SecurityUserDTO request) {
        SecurityUserDTO savedUser = authService.registerNewUser(request);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        AuthResponse response = new AuthResponse();
        try {
             response = authService.loginUser(request); // This method generates the JWT
            response.setMsg("SuccessFully Generate JWT");
            response.setStatus(HttpStatus.OK.value());
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            // Catches invalid credentials or other auth errors
            response.setMsg(e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
        }
    }
}
