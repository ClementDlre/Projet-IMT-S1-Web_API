package com.imt.demo.service;

import com.imt.demo.Repository.TokenRepository;
import com.imt.demo.builder.TokenBuilder;
import com.imt.demo.dao.TokenDao;
import com.imt.demo.dao.UserDao;
import com.imt.demo.exception.UnauthenticatedException;
import com.imt.demo.model.Token;
import com.imt.demo.model.User;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class TokenService {

    private final TokenDao tokenDao;
    private final UserDao userDao;
    private final EncryptionService encryptionService;
    private final TokenRepository tokenRepository;
    public TokenService(TokenDao tokenDao, UserDao userDao, EncryptionService encryptionService, TokenRepository tokenRepository) {
        this.tokenDao = tokenDao;
        this.userDao = userDao;
        this.encryptionService = encryptionService;
        this.tokenRepository = tokenRepository;
    }

    /**
     * Creates a new token for a user and saves it to the database.
     *
     * @param user The user for whom the token is being created.
     * @return The token created.
     */
    public Token createToken(User user) throws Exception {
        Token token = new TokenBuilder().setUser(user).build();

        tokenDao.save(token);

        return token;
    }

    /**
     * Encrypts a token object.
     *
     * @param token The token object to encrypt.
     * @return The encrypted token string.
     * @throws Exception If encryption fails.
     */
    public String encryptToken(Token token) throws Exception {
        System.out.println("encryptToken");
        System.out.println(token.getCreationDate());
        System.out.println(token.getExpirationDate());
        System.out.println("----");
        String rawToken = generateRawToken(token.getUser().getName(), token.getCreationDate());

        return this.encryptionService.encrypt(rawToken);
    }

    /**
     * Validates an encrypted token received from the client.
     *
     * @param encryptedToken The encrypted token string from the client.
     * @return True if the token is valid, false otherwise.
     */
    public boolean validateToken(String encryptedToken) {
        try {
            // Use the helper method to find the token
            Token token = findTokenByEncryptedToken(encryptedToken);

            System.out.println(token);

            // If the token is found and not expired, it is valid
            return token != null && !token.isExpired();
        } catch (Exception e) {
            System.out.println("Token validation failed: " + e.getMessage());
            return false; // Token validation failed
        }
    }

    /**
     * Finds a token in the database by decrypting the provided encrypted token.
     *
     * @param encryptedToken The encrypted token string from the client.
     * @return The matching Token object, or null if not found.
     * @throws Exception If decryption or database lookup fails.
     */
    public Token findTokenByEncryptedToken(String encryptedToken) throws Exception {
        // Decrypt the token
        String rawToken = this.encryptionService.decrypt(encryptedToken);

        System.out.println("Decrypted token: " + rawToken);
        // Parse the raw token to extract owner and creation date
        String[] tokenParts = rawToken.split("-");
        if (tokenParts.length != 3) {
            throw new UnauthenticatedException();
        }

        String owner = tokenParts[0];
        LocalDateTime creationDate = LocalDateTime.parse(tokenParts[1] + '-' + tokenParts[2], getDateFormatter()).withNano(0);

        User user = userDao.findByName(owner);
        Token token = tokenRepository.findLatestToken(user);

        if (token == null) {
            return null;
        }

        System.out.println("Token creation date: " + token.getCreationDate());


        if (!token.getCreationDate().equals(creationDate)) {
            return null;
        }

        return token;
    }

    /**
     * Generates a raw token string from a username and date/time.
     * @param username The username to include in the token.
     * @param dateTime The date/time to include in the token.
     * @return The raw token string.
     */
    private String generateRawToken(String username, LocalDateTime dateTime) {
        // Combine username and formatted date/time
        return username + "-" + dateTime.format(getDateFormatter());
    }

    private DateTimeFormatter getDateFormatter() {
        return DateTimeFormatter.ofPattern("yyyy/MM/dd-HH:mm:ss");
    }

    /**
     * Finds a user by decrypting the provided encrypted token.
     *
     * @param encryptedToken The encrypted token string from the client.
     * @return The matching User object, or null if not found.
     * @throws Exception If decryption or database lookup fails.
     */
    public User findUserByEncryptedToken(String encryptedToken) throws Exception {
        Token token = findTokenByEncryptedToken(encryptedToken);

        return token.getUser();
    }

    public Token findLatestTokenByUser(User user) {
        return tokenRepository.findLatestToken(user);
    }

    public void updateToken(Token token) {
        tokenDao.save(token);
    }
}
