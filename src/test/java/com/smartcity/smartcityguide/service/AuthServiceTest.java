package com.smartcity.smartcityguide.service;

import com.smartcity.smartcityguide.model.Role;
import com.smartcity.smartcityguide.model.User;
import com.smartcity.smartcityguide.repository.RoleRepository;
import com.smartcity.smartcityguide.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock private UserRepository userRepository;
    @Mock private RoleRepository roleRepository;
    @Mock private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthService authService;

    private User user;
    private Role role;

    @BeforeEach
    void setUp() {
        role = new Role();
        role.setId(2L);
        role.setName("ROLE_USER");

        user = new User();
        user.setId(1L);
        user.setName("Test User");
        user.setEmail("test@smartcity.com");
        user.setPassword("$2a$10$encodedpassword");
        user.setRole(role);
        user.setEnabled(true);
    }

    @Test
    @DisplayName("emailExists returns true when user found")
    void testEmailExists_True() {
        when(userRepository.findByEmail("test@smartcity.com"))
                .thenReturn(Optional.of(user));

        assertTrue(authService.emailExists("test@smartcity.com"));
    }

    @Test
    @DisplayName("emailExists returns false when user not found")
    void testEmailExists_False() {
        when(userRepository.findByEmail("unknown@smartcity.com"))
                .thenReturn(Optional.empty());

        assertFalse(authService.emailExists("unknown@smartcity.com"));
    }

    @Test
    @DisplayName("registerUser encodes password and assigns ROLE_USER")
    void testRegisterUser() {
        when(roleRepository.findByName("ROLE_USER")).thenReturn(Optional.of(role));
        when(passwordEncoder.encode("plainpassword")).thenReturn("$2a$10$encoded");
        when(userRepository.save(any(User.class))).thenReturn(user);

        authService.registerUser("Test User", "test@smartcity.com", "plainpassword");

        verify(passwordEncoder, times(1)).encode("plainpassword");
        verify(roleRepository, times(1)).findByName("ROLE_USER");
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    @DisplayName("resetPassword returns invalid when token not found")
    void testResetPassword_InvalidToken() {
        when(userRepository.findByResetToken("bad-token"))
                .thenReturn(Optional.empty());

        String result = authService.resetPassword("bad-token", "newpass123");

        assertEquals("invalid", result);
    }

    @Test
    @DisplayName("resetPassword encodes new password and clears token on success")
    void testResetPassword_Success() {
        user.setResetToken("valid-token");
        when(userRepository.findByResetToken("valid-token"))
                .thenReturn(Optional.of(user));
        when(passwordEncoder.encode("newpass123")).thenReturn("$2a$10$newencoded");
        when(userRepository.save(any(User.class))).thenReturn(user);

        String result = authService.resetPassword("valid-token", "newpass123");

        assertEquals("success", result);
        assertNull(user.getResetToken());
        verify(passwordEncoder, times(1)).encode("newpass123");
        verify(userRepository, times(1)).save(user);
    }
}