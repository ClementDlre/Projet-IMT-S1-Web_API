package com.imt.demo.controller;

import com.imt.demo.builder.UserBuilder;
import com.imt.demo.dto.TokenDto;
import com.imt.demo.dto.UserDto;
import com.imt.demo.exception.ExpiredTokenException;
import com.imt.demo.exception.UnauthenticatedException;
import com.imt.demo.model.Token;
import com.imt.demo.model.User;
import com.imt.demo.service.AuthenticationService;
import com.imt.demo.service.TokenService;
import com.imt.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/authentication")
public class AuthenticationController {

    private final UserService userService;
    private final AuthenticationService authenticationService;
    private final TokenService tokenService;

    public AuthenticationController(UserService userService, AuthenticationService authenticationService, TokenService tokenService) {
        this.userService = userService;
        this.authenticationService = authenticationService;
        this.tokenService = tokenService;
    }

    @GetMapping("/me")
    public ResponseEntity<User> me(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader) throws Exception {
        // Extract the token from the "Authorization" header
        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            String token = authorizationHeader.substring(7);
            return ResponseEntity.ok(authenticationService.authenticateByEncryptedToken(token));
        } else {
            System.out.println("No token provided");
            throw new UnauthenticatedException();
        }
    }

    @PostMapping("/login")
    public ResponseEntity<TokenDto> login(@Valid @RequestBody UserDto loginRequest) throws Exception {
        Token token = authenticationService.authenticateByCredentials(loginRequest);

        System.out.println("----");
        System.out.println(token.getCreationDate());
        System.out.println(token.getExpirationDate());
        System.out.println("----");
        return ResponseEntity.ok(
                TokenDto.from(
                        this.tokenService.encryptToken(token)
                )
        );
    }

    @PostMapping("/signup")
    public ResponseEntity<UserDto> signup(@Valid @RequestBody UserDto signupRequest) throws Exception {
        UserBuilder userBuilder = new UserBuilder()
                .setName(signupRequest.getName())
                .setPassword(signupRequest.getPassword());

        User user = userService.saveUser(userBuilder.build());

        this.tokenService.createToken(user);

        return ResponseEntity.ok(UserDto.from(user));
    }
}
