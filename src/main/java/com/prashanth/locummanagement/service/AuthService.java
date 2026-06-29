package com.prashanth.locummanagement.service;

import com.prashanth.locummanagement.dto.auth.RegisterRequest;
import com.prashanth.locummanagement.dto.auth.RegisterResponse;

public interface AuthService {

    RegisterResponse register(RegisterRequest registerRequest);
}
