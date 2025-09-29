package com.imt.demo.service;

import com.imt.demo.dto.UserDto;
import com.imt.demo.exception.ExpiredTokenException;
import com.imt.demo.exception.InvalidCredentialException;
import com.imt.demo.exception.UnauthenticatedException;
import com.imt.demo.model.Token;
import com.imt.demo.model.User;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthenticationService {

    private final UserService userService;
    private final TokenService tokenService;

    public AuthenticationService(UserService userService, TokenService tokenService) {
        this.userService = userService;
        this.tokenService = tokenService;
    }

    public User authenticateByEncryptedToken(String encryptedToken) throws Exception {
        if (!tokenService.validateToken(encryptedToken)) {
            System.out.println("Invalid token");
            throw new UnauthenticatedException();
        }

        Token token = tokenService.findTokenByEncryptedToken(encryptedToken);

        return token.getUser();
    }

    public Token authenticateByCredentials(UserDto loginRequest) throws Exception {
        System.out.println("Trying to authenticate: " + loginRequest);
        User user = userService.findByName(loginRequest.getName());

        System.out.println(user);
        Token token = null;

        if (user == null || !user.getPassword().equals(loginRequest.getPassword())) {
            throw new InvalidCredentialException();
        }

        token = tokenService.findLatestTokenByUser(user);

        if (token == null || token.isExpired()) {
            token = tokenService.createToken(user);
        } else {
            token.setExpirationDate(token.getExpirationDate().plusMinutes(30));
            tokenService.updateToken(token);
        }

        return token;
    }
}
