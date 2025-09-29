package com.imt.joueur.service;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.imt.joueur.exception.MyCustomException;
import com.imt.joueur.exception.UnauthenticatedException;
import com.imt.joueur.model.User;
import com.imt.joueur.request.PlayerRequest;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.UUID;

@Service
public class AuthenticationService {
    public AuthenticationService() {
    }

    public User validateAuthentication(String authorizationHeader) throws IOException {
        String encryptedToken = authorizationHeader.substring(7);

        URL url = new URL("http://api-authentication:8080/authentication/me");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        con.setRequestProperty("Content-Type", "application/json");
        con.setRequestProperty("Authorization", "Bearer " + encryptedToken);

        System.out.println("Sending GET request to: " + url.toString());

        int status = con.getResponseCode();

        if (status != 200) {
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(con.getErrorStream()));
            String inputLine;
            StringBuffer content = new StringBuffer();
            while ((inputLine = in.readLine()) != null) {
                content.append(inputLine);
            }
            in.close();

            String errorMessage = content.toString();

            throw new MyCustomException(status, errorMessage);
        }

        BufferedReader in = new BufferedReader(
                new InputStreamReader(con.getInputStream()));
        String inputLine;
        StringBuffer content = new StringBuffer();
        while ((inputLine = in.readLine()) != null) {
            content.append(inputLine);
        }
        in.close();

        ObjectMapper objectMapper = new ObjectMapper();
        Map<String, Object> responseMap = objectMapper.readValue(content.toString(), Map.class);

        UUID id = UUID.fromString(responseMap.get("id").toString());
        String username = responseMap.get("name").toString();
        return new User(id, username);
    }

    public User signup(PlayerRequest playerRequest) throws IOException {
        URL url = new URL("http://api-authentication:8080/authentication/signup");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);

        ObjectMapper objectMapper = new ObjectMapper();
        String jsonInputString = objectMapper.writeValueAsString(playerRequest);

        System.out.println("Sending POST request to: " + url.toString());

        try(OutputStream os = con.getOutputStream()) {
            byte[] input = jsonInputString.getBytes("utf-8");
            System.out.println(input);
            os.write(input, 0, input.length);
        }

        int status = con.getResponseCode();

        if (status != 200) {
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(con.getErrorStream()));
            String inputLine;
            StringBuffer content = new StringBuffer();
            while ((inputLine = in.readLine()) != null) {
                content.append(inputLine);
            }
            in.close();

            String errorMessage = content.toString();

            throw new MyCustomException(status, errorMessage);
        }

        BufferedReader in = new BufferedReader(
                new InputStreamReader(con.getInputStream()));
        String inputLine;
        StringBuffer content = new StringBuffer();
        while ((inputLine = in.readLine()) != null) {
            content.append(inputLine);
        }
        in.close();

        Map<String, Object> responseMap = objectMapper.readValue(content.toString(), Map.class);

        UUID id = UUID.fromString(responseMap.get("id").toString());
        String username = responseMap.get("name").toString();
        return new User(id, username);
    }

    public String login(PlayerRequest playerRequest) throws IOException {
        URL url = new URL("http://api-authentication:8080/authentication/login");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);

        ObjectMapper objectMapper = new ObjectMapper();
        String jsonInputString = objectMapper.writeValueAsString(playerRequest);

        System.out.println("Sending POST request to: " + url.toString());

        try(OutputStream os = con.getOutputStream()) {
            byte[] input = jsonInputString.getBytes("utf-8");
            os.write(input, 0, input.length);
        }

        int status = con.getResponseCode();

        if (status != 200) {
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(con.getErrorStream()));
            String inputLine;
            StringBuffer content = new StringBuffer();
            while ((inputLine = in.readLine()) != null) {
                content.append(inputLine);
            }
            in.close();

            String errorMessage = content.toString();

            throw new MyCustomException(status, errorMessage);
        }

        BufferedReader in = new BufferedReader(
                new InputStreamReader(con.getInputStream()));
        String inputLine;
        StringBuffer content = new StringBuffer();
        while ((inputLine = in.readLine()) != null) {
            content.append(inputLine);
        }
        in.close();

        return content.toString();
    }
}
