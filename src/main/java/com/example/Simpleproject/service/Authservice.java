package com.example.Simpleproject.service;

import com.example.Simpleproject.dto.LoginRequest;
import com.example.Simpleproject.dto.RegisterRequest;
import com.example.Simpleproject.entity.UserEntity;

public interface Authservice {

String register(RegisterRequest request);
    String login(LoginRequest request);
}
