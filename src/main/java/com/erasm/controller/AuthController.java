package com.erasm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.JwtResponseDTO;
import com.erasm.dto.LoginDTO;
import com.erasm.security.JwtUtil;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public JwtResponseDTO login(@RequestBody LoginDTO loginDTO) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginDTO.getEmail(),
                        loginDTO.getPassword()));

        String token = jwtUtil.generateToken(loginDTO.getEmail());

        return new JwtResponseDTO(token);

    }

    @PostMapping("/logout")
    public String logout() {

        return "Logged Out Successfully. Please remove the JWT token from the client.";

    }

}