package com.imt.demo.builder;

import com.imt.demo.model.Token;
import com.imt.demo.model.User;

import java.time.LocalDateTime;

public class TokenBuilder {
    private User user;
    private LocalDateTime creationDate = LocalDateTime.now().withNano(0);
    private LocalDateTime expirationDate = LocalDateTime.now().plusHours(1).withNano(0);

    public TokenBuilder setUser(User user) {
        this.user = user;
        return this;
    }

    public TokenBuilder setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
        return this;
    }

    public TokenBuilder setExpirationDate(LocalDateTime expirationDate) {
        this.expirationDate = expirationDate;
        return this;
    }

    public Token build() {
        return new Token(user, creationDate, expirationDate);
    }
}
