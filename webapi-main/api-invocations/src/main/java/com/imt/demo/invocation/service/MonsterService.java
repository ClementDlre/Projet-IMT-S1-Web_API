package com.imt.demo.invocation.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.imt.demo.invocation.exception.MyCustomException;
import com.imt.demo.invocation.request.MonsterCreateRequest;
import org.springframework.stereotype.Service;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

@Service
public class MonsterService {

    public String createMonster(MonsterCreateRequest monsterCreateRequest) throws IOException {
        URL url = new URL("http://api-monster:8080/monster");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);

        ObjectMapper objectMapper = new ObjectMapper();
        String jsonInputString = objectMapper.writeValueAsString(monsterCreateRequest);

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