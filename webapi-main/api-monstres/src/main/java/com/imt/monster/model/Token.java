package com.imt.monster.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Setter
@Getter
@Document
public class Token {
    private String token;
    private LocalDateTime creationDate;
    private LocalDateTime expirationDate;

    public Token(String token, LocalDateTime creationDate, LocalDateTime expirationDate) {
        this.token = token;
        this.creationDate = creationDate;
        this.expirationDate = expirationDate;
    }
}
