package com.erasm.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import com.erasm.dto.UserDTO;
import com.erasm.entity.Role;
import com.erasm.entity.User;
import com.erasm.repository.RoleRepository;
import com.erasm.repository.UserRepository;
import com.erasm.service.impl.UserServiceImpl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserServiceImpl userService;
    
    @Mock
    private AuditLogService auditLogService;

    @Test
    void registerUser_ShouldSaveUser() {

        UserDTO dto = new UserDTO();

        dto.setFirstName("Priya");
        dto.setLastName("R");
        dto.setEmail("priya@gmail.com");
        dto.setPassword("password123");
        dto.setPhone("9876543210");
        dto.setRoleId(1L);

        Role role = new Role();
        role.setRoleId(1L);

        when(userRepository.findByEmail(dto.getEmail()))
                .thenReturn(Optional.empty());

        when(roleRepository.findById(1L))
                .thenReturn(Optional.of(role));

        when(passwordEncoder.encode(any()))
                .thenReturn("encrypted");

        when(userRepository.save(any(User.class)))
                .thenAnswer(i -> i.getArgument(0));

        User saved = userService.registerUser(dto);

        assertNotNull(saved);

        assertEquals("Priya", saved.getFirstName());

        verify(userRepository).save(any(User.class));

    }

}