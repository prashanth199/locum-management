package com.prashanth.locummanagement.dto.auth;

import com.prashanth.locummanagement.entity.enums.Role;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegisterResponse {

    private Long id;
    private String name;
    private String email;
    private Role role;
    private String message;
}
