package com.ezscript;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import io.github.cdimascio.dotenv.Dotenv;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class LLMClient {

    // Load key from .env file
    private static final Dotenv dotenv = Dotenv.load();
    private static final String API_KEY = dotenv.get("API_KEY");

    private static final String API_URL =
            "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + API_KEY;

    private static final Gson gson = new Gson();

    public String translate(String englishPrompt) {
        try {
            return callGemini(englishPrompt);
        } catch (Exception e) {
            e.printStackTrace();
            return "print \"AI Error: " + e.getMessage() + "\";";
        }
    }

    private String callGemini(String userPrompt) throws IOException, InterruptedException {
        // 1. Build JSON Request (Gemini Structure)
        // Combine System Rules + User Prompt into one block of text
        String fullPrompt =
                "You are a strict code translator for EZScript.\n" +
                        "Rules:\n" +
                        "1. Variables: 'var x = 10;'\n" +
                        "2. Print: 'print x;'\n" +
                        "3. Output ONLY code. No markdown, no conversation.\n\n" +
                        "User Request: " + userPrompt;

        JsonObject part = new JsonObject();
        part.addProperty("text", fullPrompt);

        JsonArray parts = new JsonArray();
        parts.add(part);

        JsonObject content = new JsonObject();
        content.add("parts", parts);

        JsonArray contents = new JsonArray();
        contents.add(content);

        JsonObject rootRequest = new JsonObject();
        rootRequest.add("contents", contents);

        String jsonBody = gson.toJson(rootRequest);

        // 2. Send Request
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        // 3. Receive Response
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("API Error: " + response.statusCode() + " " + response.body());
        }

        // 4. Parse Gemini Response
        JsonObject responseJson = gson.fromJson(response.body(), JsonObject.class);
        JsonArray candidates = responseJson.getAsJsonArray("candidates");

        if (candidates != null && candidates.size() > 0) {
            JsonObject firstCandidate = candidates.get(0).getAsJsonObject();
            JsonObject contentObj = firstCandidate.getAsJsonObject("content");
            JsonArray partsArray = contentObj.getAsJsonArray("parts");

            if (partsArray.size() > 0) {
                String text = partsArray.get(0).getAsJsonObject().get("text").getAsString();
                return cleanCode(text);
            }
        }

        return "print \"AI returned no content.\";";
    }

    private String cleanCode(String content) {
        content = content.trim();
        if (content.startsWith("```")) {
            int firstNewline = content.indexOf("\n");
            if (firstNewline != -1) {
                content = content.substring(firstNewline + 1);
            }
            if (content.endsWith("```")) {
                content = content.substring(0, content.length() - 3);
            }
        }
        return content.trim();
    }
}