package com.blogsite.user;

import com.blogsite.exception.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void register_validInput_savesUser() {
        when(userRepository.existsByUsername("alice")).thenReturn(false);
        when(userRepository.existsByEmail("alice@example.com")).thenReturn(false);

        RegisterRequest request = new RegisterRequest();
        request.setUsername("alice");
        request.setEmail("alice@example.com");
        request.setPassword("alice123");

        userService.register(request);

        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void register_duplicateUsername_throwsError() {
        when(userRepository.existsByUsername("alice")).thenReturn(true);

        RegisterRequest request = new RegisterRequest();
        request.setUsername("alice");
        request.setEmail("alice@example.com");
        request.setPassword("alice123");

        assertThrows(IllegalArgumentException.class,
                () -> userService.register(request));
    }

    @Test
    void register_duplicateEmail_throwsError() {
        when(userRepository.existsByUsername("alice")).thenReturn(false);
        when(userRepository.existsByEmail("alice@example.com")).thenReturn(true);

        RegisterRequest request = new RegisterRequest();
        request.setUsername("alice");
        request.setEmail("alice@example.com");
        request.setPassword("alice123");

        assertThrows(IllegalArgumentException.class,
                () -> userService.register(request));
    }

    @Test
    void login_correctCredentials_returnsResponse() {
        User storedUser = User.builder()
                .id(1L).username("alice")
                .email("alice@example.com")
                .passwordHash("alice123")
                .role(Role.USER)
                .build();
        when(userRepository.findByUsername("alice")).thenReturn(Optional.of(storedUser));

        LoginRequest request = new LoginRequest();
        request.setUsername("alice");
        request.setPassword("alice123");

        LoginResponse resp = userService.login(request);

        assertEquals("alice", resp.getUsername());
        assertEquals("USER",  resp.getRole());
    }

    @Test
    void login_wrongPassword_throwsError() {
        User storedUser = User.builder()
                .id(1L).username("alice")
                .email("alice@example.com")
                .passwordHash("alice123")
                .role(Role.USER)
                .build();
        when(userRepository.findByUsername("alice")).thenReturn(Optional.of(storedUser));

        LoginRequest request = new LoginRequest();
        request.setUsername("alice");
        request.setPassword("wrongpassword");

        assertThrows(IllegalArgumentException.class,
                () -> userService.login(request));
    }

    @Test
    void login_unknownUser_throwsNotFound() {
        when(userRepository.findByUsername("alice")).thenReturn(Optional.empty());

        LoginRequest request = new LoginRequest();
        request.setUsername("alice");
        request.setPassword("alice123");

        assertThrows(ResourceNotFoundException.class,
                () -> userService.login(request));
    }
}