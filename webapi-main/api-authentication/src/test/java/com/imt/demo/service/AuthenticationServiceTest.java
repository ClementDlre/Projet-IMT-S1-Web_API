package com.imt.demo.service;

import com.imt.demo.builder.TokenBuilder;
import com.imt.demo.dto.UserDto;
import com.imt.demo.exception.ExpiredTokenException;
import com.imt.demo.exception.UnauthenticatedException;
import com.imt.demo.model.Token;
import com.imt.demo.model.User;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDateTime;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthenticationServiceTest {
    private final TokenService tokenService = Mockito.mock(TokenService.class);

    private final UserService userService = Mockito.mock(UserService.class);

    private final AuthenticationService authenticationService = new AuthenticationService(userService, tokenService);
    @Test
    void testAuthenticateByToken_Success() throws Exception {
        String encryptedToken = "encryptedToken";
        User user = new User("testUser", "testPassword");
        Token token = new TokenBuilder().setUser(user).build();

        when(tokenService.findTokenByEncryptedToken(encryptedToken)).thenReturn(token);
        when(tokenService.validateToken(encryptedToken)).thenReturn(true);

        User result = authenticationService.authenticateByEncryptedToken(encryptedToken);

        assertNotNull(result);
        assertEquals("testUser", result.getName());
        verify(tokenService, times(1)).validateToken(encryptedToken);
        verify(tokenService, times(1)).findTokenByEncryptedToken(encryptedToken);
    }

    @Test
    void testAuthenticateByToken_InvalidToken() throws Exception {
        String encryptedToken = "invalidToken";
        when(tokenService.validateToken(encryptedToken)).thenReturn(false);

        assertThrows(UnauthenticatedException.class, () -> authenticationService.authenticateByEncryptedToken(encryptedToken));
        verify(tokenService, times(1)).validateToken(encryptedToken);
        verify(tokenService, never()).findTokenByEncryptedToken(anyString());
    }

    @Test
    void testAuthenticateByCredentials_Success() throws Exception {
        User user = new User("testUser", "testPassword");
        UserDto loginRequest = UserDto.from(user);
        Token token = new TokenBuilder().setUser(user).build();

        when(userService.findByName("testUser")).thenReturn(user);
        when(tokenService.createToken(user)).thenReturn(token);

        Token result = authenticationService.authenticateByCredentials(loginRequest);

        assertNotNull(result);
        assertEquals("testUser", result.getUser().getName());
        verify(userService, times(1)).findByName("testUser");
        verify(tokenService, times(1)).createToken(user);
    }

    @Test
    void testAuthenticateByCredentials_ExpiredToken() throws Exception {
        User user = new User("testUser", "testPassword");
        UserDto loginRequest = UserDto.from(user);

        Token token = new TokenBuilder()
                .setUser(user)
                .setCreationDate(LocalDateTime.now().minusHours(10))
                .setExpirationDate(LocalDateTime.now().minusHours(5))
                .build();

        when(userService.findUserByNameAndPassword("testUser", "testPassword")).thenReturn(user);
        when(tokenService.findLatestTokenByUser(any(User.class))).thenReturn(token);
        verify(tokenService, never()).createToken(user);
        verify(userService, never()).saveUser(user);
    }
}
