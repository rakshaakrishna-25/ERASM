package com.erasm.service;

import com.erasm.dto.ChangePasswordDTO;
import com.erasm.dto.LoginDTO;
import com.erasm.dto.LoginResponseDTO;
import com.erasm.dto.UserDTO;
import com.erasm.entity.User;

public interface UserService {

    User registerUser(UserDTO userDTO);

    LoginResponseDTO login(LoginDTO loginDTO);
    
    void changePassword(Long userId,
            ChangePasswordDTO dto);
    
    
}