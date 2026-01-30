package com.healthcare.auth.controller;

import com.healthcare.auth.Exception.BadRequestException;
import com.healthcare.auth.dto.LoginRequestDto;
import com.healthcare.auth.dto.LoginResponseDto;
import com.healthcare.auth.dto.RegisterRequestDto;
import com.healthcare.auth.dto.RegisterResponseDto;
import com.healthcare.auth.entity.User;
import com.healthcare.auth.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/auth")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponseDto> registerUser(@RequestBody RegisterRequestDto dto)  {
        RegisterResponseDto response = userService.register(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> loginUser(@RequestBody LoginRequestDto loginRequestDto){
        LoginResponseDto loginResponseDto=userService.login(loginRequestDto);
        return ResponseEntity.ok(loginResponseDto);
    }

}
