package com.healthcare.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RegisterResponseDto {
    private long id;
    private String name;
    private int age;
    private String email;
    private String role;
    private String  mobileNumber;
}
