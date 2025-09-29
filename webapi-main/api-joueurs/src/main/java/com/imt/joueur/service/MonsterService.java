package com.imt.joueur.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.imt.joueur.exception.MyCustomException;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.UUID;

@Service
public class MonsterService {

    public String getMonster(String authorizationHeader) throws IOException {
        String encryptedToken = authorizationHeader.substring(7);

        URL url = new URL("http://api-monster:8080/monster/me");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        con.setRequestProperty("Authorization", "Bearer " + encryptedToken);
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);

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

        BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream(), "utf-8"));
        StringBuilder response = new StringBuilder();
        String responseLine;
        while ((responseLine = in.readLine()) != null) {
            response.append(responseLine.trim());
        }
        in.close();

        return response.toString();
    }

    public String delete(String authorizationHeader, UUID idMonster) throws IOException {
        String encryptedToken = authorizationHeader.substring(7);

        URL url = new URL("http://api-monster:8080/monster/delete");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("DELETE");
        con.setRequestProperty("Authorization", "Bearer " + encryptedToken);
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);

        System.out.println("Sending DELETE request to: " + url.toString());

        String jsonInputString = "\"" + idMonster.toString() + "\"";

        try (OutputStream os = con.getOutputStream()) {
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

        BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream(), "utf-8"));
        StringBuilder response = new StringBuilder();
        String responseLine;
        while ((responseLine = in.readLine()) != null) {
            response.append(responseLine.trim());
        }
        in.close();

        return response.toString();
    }
}