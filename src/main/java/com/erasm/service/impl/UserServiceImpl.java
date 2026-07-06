package com.erasm.service.impl;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.erasm.dto.ChangePasswordDTO;
import com.erasm.dto.LoginDTO;
import com.erasm.dto.LoginResponseDTO;
import com.erasm.dto.UserDTO;
import com.erasm.entity.Role;
import com.erasm.entity.User;
import com.erasm.exception.UserAlreadyExistsException;  
import com.erasm.repository.RoleRepository;
import com.erasm.repository.UserRepository;
import com.erasm.service.AuditLogService;
import com.erasm.service.UserService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.erasm.dto.LoginDTO;
import com.erasm.dto.LoginResponseDTO;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private AuditLogService auditLogService;
    
    private static final Logger logger =
            LoggerFactory.getLogger(UserServiceImpl.class);

    @Override
    public User registerUser(UserDTO userDTO) {

        if(userRepository.findByEmail(userDTO.getEmail()).isPresent()) {
            throw new UserAlreadyExistsException("Email already exists");
        }

        Role role = roleRepository.findById(userDTO.getRoleId())
                .orElseThrow(() -> new RuntimeException("Role not found"));

        User user = new User();

        user.setFirstName(userDTO.getFirstName());
        user.setLastName(userDTO.getLastName());
        user.setEmail(userDTO.getEmail());
        user.setPassword(
                passwordEncoder.encode(
                		userDTO.getPassword()));
        user.setPhone(userDTO.getPhone());
        user.setStatus("ACTIVE");
        user.setRole(role);

        logger.info("Registering User : {}", userDTO.getEmail());
        User savedUser = userRepository.save(user);

        logger.info("User Registered Successfully : {}", savedUser.getEmail());
        
        
        auditLogService.logAction(
                "CREATE_USER",
                "Admin",
                "Created User " + savedUser.getEmail()
        );

       
        return savedUser;

    }

    @Override
    public LoginResponseDTO login(LoginDTO loginDTO) {

        User user = userRepository.findByEmail(loginDTO.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("User Not Found"));

        if(passwordEncoder.matches(loginDTO.getPassword(),
                user.getPassword())) {

            return new LoginResponseDTO(
                    true,
                    "Login Successful");

        }

        return new LoginResponseDTO(
                false,
                "Invalid Password");

    }
    
    @Override
    public void changePassword(Long userId,
                               ChangePasswordDTO dto) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User Not Found"));

        if (!passwordEncoder.matches(
                dto.getOldPassword(),
                user.getPassword())) {

            throw new RuntimeException("Old Password is Incorrect");

        }

        user.setPassword(
                passwordEncoder.encode(
                        dto.getNewPassword()));

        userRepository.save(user);

        auditLogService.logAction(
                "CHANGE_PASSWORD",
                user.getEmail(),
                "Password Changed Successfully");

    }
}