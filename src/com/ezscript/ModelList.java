package com.ezscript;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import io.github.cdimascio.dotenv.Dotenv;

public class ModelList {
    public static void main(String[] args) {
        try {
            // Load Key
            Dotenv dotenv = Dotenv.load();
            String apiKey = dotenv.get("API_KEY");

            // Endpoint to list models
            String url = "https://generativelanguage.googleapis.com/v1beta/models?key=" + apiKey;

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("Status: " + response.statusCode());
            System.out.println("Available Models JSON:\n" + response.body());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}