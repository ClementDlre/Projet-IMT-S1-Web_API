package com.imt.joueur.service;

import com.imt.joueur.exception.MyCustomException;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

@Service
public class InvocationService {

    public String invoke(String authorizationHeader) throws IOException {
        String encryptedToken = authorizationHeader.substring(7);

        URL url = new URL("http://api-invocation:8080/invocation-history/create");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");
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
}