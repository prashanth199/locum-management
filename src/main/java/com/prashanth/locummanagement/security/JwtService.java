package com.prashanth.locummanagement.security;


import com.prashanth.locummanagement.entity.User;

public interface JwtService {
    String generateToken(User user);

    String extractUsername(String token);

    boolean isTokenValid(String token, String email);
}
