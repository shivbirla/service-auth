package com.opl.serviceImpl;

import com.opl.domain.User;
import com.opl.repository.UserRepository;
import com.opl.request.AuthRequest;
import com.opl.request.AuthResponse;
import com.opl.request.SecurityUserDTO;
import com.opl.service.AuthService;
import com.opl.utils.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthServiceImpl implements AuthService {

        @Autowired
        private AuthenticationManager authenticationManager;

        @Autowired
        private JwtService jwtService;

        @Autowired
        private UserRepository userRepository;

        @Autowired
        PasswordEncoder passwordEncoder;

        @Override
        @Transactional
        public SecurityUserDTO registerNewUser(SecurityUserDTO request) {

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        User savedUser = userRepository.save(user);

        SecurityUserDTO response = new SecurityUserDTO();
        response.setId(savedUser.getId());
        response.setUsername(savedUser.getUsername());
        response.setRole(savedUser.getRole());
        return response;
    }

    @Override
    public AuthResponse loginUser(AuthRequest request) {
            try {
                Authentication authentication = authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
                );

                if (authentication.isAuthenticated()) {
                    User user = (User) authentication.getPrincipal();
                    AuthResponse authResponse = new AuthResponse();
                    authResponse.setId(user.getId());
                    authResponse.setUsername(user.getUsername());
                    authResponse.setToken(jwtService.generateToken(user));
                    return authResponse;

                } else {
                    throw new RuntimeException("Authentication failed for user: " + request.getUsername());
                }

            } catch (AuthenticationException e) {
                // Catches exceptions like BadCredentialsException or DisabledException
                throw new RuntimeException("Invalid username or password.", e);
            }
        }

    }

