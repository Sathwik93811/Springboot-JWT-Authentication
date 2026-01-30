package com.healthcare.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponseDto {
    private long id;
    private String message;
    private String token;
    private String name;
    private String email;
    private String role;
}
