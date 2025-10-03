package com.opl.service;

import com.opl.request.AuthRequest;
import com.opl.request.AuthResponse;
import com.opl.request.SecurityUserDTO;

public interface AuthService {
    SecurityUserDTO registerNewUser(SecurityUserDTO request);

    AuthResponse loginUser(AuthRequest request);
}
