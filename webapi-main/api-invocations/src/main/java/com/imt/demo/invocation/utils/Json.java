package com.imt.demo.invocation.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.imt.demo.invocation.model.Invocation;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class Json {
    public static String loadJSONFromResources(String fileName) {
        try (InputStream inputStream = Json.class.getClassLoader().getResourceAsStream(fileName)) {
            if (inputStream == null) {
                System.err.println("File not found: " + fileName);
                return null;
            }
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static List<Invocation> getMonsterFromJson() {
        String jsonFileName = "templates/monsters.json";
        String jsonContent = loadJSONFromResources(jsonFileName);

        if (jsonContent != null) {
            ObjectMapper objectMapper = new ObjectMapper();
            try {
                List<Invocation> invocations = objectMapper.readValue(jsonContent, new TypeReference<List<Invocation>>() {});
                return invocations;
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            System.err.println("Failed to load JSON file.");
        }
        return null;
    }

}
