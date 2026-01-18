package com.example.Simpleproject.controller;

import com.example.Simpleproject.dto.LoginRequest;
import com.example.Simpleproject.dto.RegisterRequest;
import com.example.Simpleproject.service.Authservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class UserController {

    @Autowired
    private Authservice authservice;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register12")
    public String register(@RequestBody RegisterRequest request) {
        System.out.println("REGISTER API HIT");
        System.out.println(request.getUsername());
        System.out.println(request.getEmail());
        return authservice.register(request);
    }


    @PostMapping("/loginssds")
    public String login(@RequestBody LoginRequest request) {
        return authservice.login(request);
    }
}


