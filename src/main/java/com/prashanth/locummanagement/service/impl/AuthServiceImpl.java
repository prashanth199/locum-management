package com.prashanth.locummanagement.service.impl;

import com.prashanth.locummanagement.dto.auth.LoginRequest;
import com.prashanth.locummanagement.dto.auth.LoginResponse;
import com.prashanth.locummanagement.dto.auth.RegisterRequest;
import com.prashanth.locummanagement.dto.auth.RegisterResponse;
import com.prashanth.locummanagement.entity.User;
import com.prashanth.locummanagement.entity.enums.Role;
import com.prashanth.locummanagement.exception.BusinessException;
import com.prashanth.locummanagement.repository.UserRepository;
import com.prashanth.locummanagement.security.JwtService;
import com.prashanth.locummanagement.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Transactional
    @Override
    public RegisterResponse register(RegisterRequest registerRequest) {

        String email = registerRequest.getEmail().trim().toLowerCase();

        if(userRepository.existsByEmail(registerRequest.getEmail())) {
            throw new BusinessException("Email already exists");
        }

        if(registerRequest.getRole()== Role.ADMIN){
            throw new BusinessException("Admin Registration Not Allowed");
        }
        String encodedPassword = passwordEncoder.encode(registerRequest.getPassword());


        User user = User.builder()
                .name(registerRequest.getName())
                .email(email)
                .password(encodedPassword)
                .role(registerRequest.getRole())
                .build();

        User savedUser = userRepository.save(user);

        return RegisterResponse.builder()
                .id(savedUser.getId())
                .name(savedUser.getName())
                .email(savedUser.getEmail())
                .role(savedUser.getRole())
                .message("Registration successful")
                .build();
    }

    @Override
    public LoginResponse login(LoginRequest loginRequest) {

        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new BusinessException("Invalid email or password"));

        if(!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new BusinessException("Invalid credentials");
        }

        String token = jwtService.generateToken(user);
        return LoginResponse.builder()
                .accessToken(token)
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }
}
