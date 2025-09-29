package com.imt.demo.service;

import com.imt.demo.Repository.TokenRepository;
import com.imt.demo.builder.TokenBuilder;
import com.imt.demo.dao.TokenDao;
import com.imt.demo.dao.UserDao;
import com.imt.demo.model.Token;
import com.imt.demo.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TokenServiceTest {

    @Mock
    private TokenDao tokenDao = Mockito.mock(TokenDao.class);

    @Mock
    private UserDao userDao = Mockito.mock(UserDao.class);

    @Mock
    private EncryptionService encryptionService = Mockito.mock(EncryptionService.class);

    @Mock
    private TokenRepository tokenRepository = Mockito.mock(TokenRepository.class);

    @InjectMocks
    private TokenService tokenService = new TokenService(tokenDao, userDao, encryptionService, tokenRepository);

    @Test
    void testCreateToken() throws Exception {
        User user = new User("testUser", "testPassword");
        Token token = new TokenBuilder().setUser(user).build();
        when(tokenDao.save(any(Token.class))).thenReturn(token);

        Token result = tokenService.createToken(user);

        assertNotNull(result);
        verify(tokenDao, times(1)).save(any(Token.class));
    }

    @Test
    void testValidateToken() throws Exception {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd-HH:mm:ss");
        LocalDateTime creationDate = LocalDateTime.parse("2023/10/10-10:10:10", formatter);

        User user = new User("testUser", "testPassword");
        Token token = new TokenBuilder().setUser(user).setCreationDate(creationDate).build();

        when(encryptionService.decrypt(anyString())).thenReturn("testUser-2023/10/10-10:10:10");
        when(userDao.findByName("testUser")).thenReturn(user);
        when(tokenRepository.findLatestToken(any(User.class))).thenReturn(token);

        boolean isValid = tokenService.validateToken("encryptedToken");

        assertTrue(isValid);
        verify(encryptionService, times(1)).decrypt(anyString());
        verify(tokenRepository, times(1)).findLatestToken(any(User.class));
    }

    @Test
    void testFindUserByEncryptedToken() throws Exception {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd-HH:mm:ss");
        LocalDateTime creationDate = LocalDateTime.parse("2023/10/10-10:10:10", formatter);

        User user = new User("testUser", "testPassword");
        Token token = new TokenBuilder().setUser(user).setCreationDate(creationDate).build();

        when(encryptionService.decrypt(anyString())).thenReturn("testUser-2023/10/10-10:10:10");
        when(userDao.findByName("testUser")).thenReturn(user);
        when(tokenRepository.findLatestToken(any(User.class))).thenReturn(token);

        Token result = tokenService.findTokenByEncryptedToken("encryptedToken");

        assertNotNull(result);
        verify(encryptionService, times(1)).decrypt(anyString());
        verify(tokenRepository, times(1)).findLatestToken(any(User.class));
    }
}