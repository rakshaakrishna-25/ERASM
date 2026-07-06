package com.erasm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;

import com.erasm.dto.ChangePasswordDTO;
import com.erasm.dto.LoginDTO;
import com.erasm.dto.LoginResponseDTO;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import com.erasm.dto.UserDTO;
import com.erasm.entity.User;
import com.erasm.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User registerUser(@Valid @RequestBody UserDTO dto){

        return userService.registerUser(dto);

    }
    @PostMapping("/login")
    public LoginResponseDTO login(
            @Valid
            @RequestBody LoginDTO loginDTO){

        return userService.login(loginDTO);

    }

    //@PreAuthorize("isAuthenticated()")
    @PutMapping("/{id}/change-password")
    public String changePassword(
            @PathVariable Long id,
            @RequestBody ChangePasswordDTO dto){

        userService.changePassword(id, dto);

        return "Password Changed Successfully";

    }
    
    
}