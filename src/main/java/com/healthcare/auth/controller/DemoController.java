package com.healthcare.auth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/api/secure/hello")
    public String sayHello() {
        return "✅ JWT Authentication Successful! You have accessed a protected endpoint.";
    }
}
