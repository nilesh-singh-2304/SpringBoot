package com.javaProj.javaProj.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.javaProj.javaProj.Security.AuthService;
import com.javaProj.javaProj.dto.LoginRequestDto;
import com.javaProj.javaProj.dto.LoginResponseDto;
import com.javaProj.javaProj.dto.SignupResponseDto;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto) {
        LoginResponseDto response = authService.login(loginRequestDto);
        return ResponseEntity.ok(response) ;
    }

    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDto> signup(@RequestBody LoginRequestDto loginRequestDto) {
        SignupResponseDto response = authService.signup(loginRequestDto);
        return ResponseEntity.ok(response) ;
    }
}
