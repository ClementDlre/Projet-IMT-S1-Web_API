package com.imt.demo.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.imt.demo.builder.TokenBuilder;
import com.imt.demo.dto.UserDto;
import com.imt.demo.model.Token;
import org.json.JSONObject;

import com.imt.demo.exception.GlobalExceptionHandler;
import com.imt.demo.exception.UnauthenticatedException;
import com.imt.demo.exception.ValidationExceptionHandler;
import com.imt.demo.model.User;
import com.imt.demo.service.AuthenticationService;
import com.imt.demo.service.TokenService;
import com.imt.demo.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.ArrayList;
import java.util.UUID;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
public class AuthenticationControllerTest {

    private MockMvc mvc;
    private ObjectMapper objectMapper = new ObjectMapper();

    @Mock
    private UserService userService;

    @Mock
    private AuthenticationService authenticationService;

    @Mock
    private TokenService tokenService;

    @InjectMocks
    private AuthenticationController authenticationController;

    @BeforeEach
    public void setup() {
        mvc = MockMvcBuilders.standaloneSetup(authenticationController)
                .setControllerAdvice(new GlobalExceptionHandler(), new ValidationExceptionHandler())
                .build();
    }

    @Test
    public void testLogin() throws Exception {
        // Arrange
        User user = new User("UsernameWithAtleast10chars", "PasswordWithAtleast20chars");
        UserDto loginRequest = UserDto.from(user);

        String encryptedToken = "encryptedToken";

        when(authenticationService.authenticateByCredentials(any(UserDto.class))).thenReturn(new TokenBuilder().setUser(user).build());
        when(tokenService.encryptToken(any(Token.class))).thenReturn(encryptedToken);

        // Act & Assert
        mvc.perform(post("/authentication/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginRequest)))
                .andExpect(status().isOk())
                .andExpect(content().string("{\"token\":\"encryptedToken\"}"));
    }

    @Test
    public void testLoginFailure() throws Exception {
        // Arrange
        User user = new User("UsernameWithAtleast10chars", "PasswordWithAtleast20chars");
        UserDto loginRequest = UserDto.from(user);

        when(authenticationService.authenticateByCredentials(any(UserDto.class)))
                .thenThrow(new UnauthenticatedException());

        // Act & Assert
        mvc.perform(post("/authentication/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginRequest)))
                .andExpect(status().isUnauthorized());
    }

    @Test
    public void testMe() throws Exception {
        // Arrange
        String tokenHeader = "Bearer encryptedToken";
        User user = new User("testUser", "testPassword");

        when(authenticationService.authenticateByEncryptedToken("encryptedToken")).thenReturn(user);

        // Act
        MvcResult result = mvc.perform(get("/authentication/me")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header(HttpHeaders.AUTHORIZATION, tokenHeader))
                .andExpect(status().isOk())
                .andReturn();

        // Assert
        String jsonResponse = result.getResponse().getContentAsString();
        JSONObject jsonObject = new JSONObject(jsonResponse);
        UserDto responseUser = new UserDto(UUID.fromString(jsonObject.getString("id")), jsonObject.getString("name"), jsonObject.getString("password"));

        assertEquals(user.getName(), responseUser.getName());
        assertEquals(user.getPassword(), responseUser.getPassword());
    }

    @Test
    public void testMeFailure() throws Exception {
        // Arrange
        String tokenHeader = "Bearer invalidToken";
        when(authenticationService.authenticateByEncryptedToken("invalidToken")).thenThrow(new UnauthenticatedException());

        // Act & Assert
        mvc.perform(get("/authentication/me")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header(HttpHeaders.AUTHORIZATION, tokenHeader))
                .andExpect(status().isUnauthorized());
    }

    @Test
    public void testSignup() throws Exception {
        // Arrange
        User user = new User("UsernameWithAtleast10chars", "PasswordWithAtleast20chars");
        UserDto signupRequest = UserDto.from(user);

        when(userService.saveUser(any(User.class))).thenReturn(user);
        when(tokenService.createToken(any(User.class))).thenReturn(new TokenBuilder().setUser(user).build());

        // Act
        MvcResult result = mvc.perform(post("/authentication/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(signupRequest)))
                .andExpect(status().isOk())
                .andReturn();

        // Assert
        String jsonResponse = result.getResponse().getContentAsString();
        JSONObject jsonObject = new JSONObject(jsonResponse);
        UserDto responseUser = new UserDto(UUID.fromString(jsonObject.getString("id")), jsonObject.getString("name"), jsonObject.getString("password"));

        assertEquals(user.getName(), responseUser.getName());
        assertEquals(user.getPassword(), responseUser.getPassword());
    }

    @Test
    public void testSignupFailure() throws Exception {
        // Username and password are too short
        User user = new User("short", "short");
        UserDto signupRequest = UserDto.from(user);
        
        mvc.perform(post("/authentication/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(signupRequest)))
                .andExpect(status().isBadRequest());
    }
}
