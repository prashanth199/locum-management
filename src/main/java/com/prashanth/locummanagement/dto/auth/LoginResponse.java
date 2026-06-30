package com.prashanth.locummanagement.dto.auth;

import com.prashanth.locummanagement.entity.enums.Role;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponse {
    private String accessToken;
    private String email;
    private Role role;

}
