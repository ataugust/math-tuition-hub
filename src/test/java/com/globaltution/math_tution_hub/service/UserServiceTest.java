package com.globaltution.math_tution_hub.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mindrot.jbcrypt.BCrypt;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.globaltution.math_tution_hub.model.User;
import com.globaltution.math_tution_hub.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setId(1L);
        testUser.setName("Test User");
        testUser.setEmail("test@test.com");
        testUser.setPassword("password123");
        testUser.setRole("STUDENT");
    }

    @Test
    void testRegisterSuccess() {
        when(userRepository.findByEmail("test@test.com")).thenReturn(null);
        when(userRepository.save(any(User.class))).thenReturn(1);

        User registeredUser = userService.register(testUser);

        assertNotNull(registeredUser);
        assertNotEquals("password123", registeredUser.getPassword());
        assertTrue(BCrypt.checkpw("password123", registeredUser.getPassword()));
        verify(userRepository, times(1)).save(testUser);
    }

    @Test
    void testRegisterDuplicateEmail() {
        when(userRepository.findByEmail("test@test.com")).thenReturn(testUser);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            userService.register(testUser);
        });

        assertEquals("Email already exists", exception.getMessage());
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void testLoginSuccess() {
        String rawPassword = "password123";
        testUser.setPassword(BCrypt.hashpw(rawPassword, BCrypt.gensalt()));
        when(userRepository.findByEmail("test@test.com")).thenReturn(testUser);

        User loggedInUser = userService.login("test@test.com", rawPassword);

        assertNotNull(loggedInUser);
        assertEquals("test@test.com", loggedInUser.getEmail());
    }

    @Test
    void testLoginInvalidCredentials() {
        String rawPassword = "password123";
        testUser.setPassword(BCrypt.hashpw(rawPassword, BCrypt.gensalt()));
        when(userRepository.findByEmail("test@test.com")).thenReturn(testUser);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            userService.login("test@test.com", "wrongpassword");
        });

        assertEquals("Invalid credentials", exception.getMessage());
    }

    @Test
    void testLoginUserNotFound() {
        when(userRepository.findByEmail("unknown@test.com")).thenReturn(null);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            userService.login("unknown@test.com", "password123");
        });

        assertEquals("Invalid credentials", exception.getMessage());
    }
}
