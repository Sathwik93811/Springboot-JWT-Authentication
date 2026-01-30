package com.healthcare.auth.dto;

import lombok.Data;

@Data
public class RegisterRequestDto {
    private String name;
    private int age;
    private String email;
    private String password;
    private String mobileNumber;

}
