package com.example.mentalhealth.ai;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Component
public class GeminiClient {

    private final WebClient webClient;

    @Value("${gemini.api.url}")
    private String apiUrl;

    public GeminiClient(WebClient.Builder builder) {
        this.webClient = builder.build();
    }

    public String analyzeText(String prompt) {
        Map<String, Object> requestBody = Map.of(
            "contents", new Object[]{
                Map.of("parts", new Object[]{
                    Map.of("text", prompt)
                })
            }
        );

        return webClient.post()
            .uri(apiUrl)
            .bodyValue(requestBody)
            .retrieve()
            .bodyToMono(Map.class)
            .map(response -> {
                var candidates = (java.util.List<?>) response.get("candidates");
                if (candidates != null && !candidates.isEmpty()) {
                    var content = ((Map<?, ?>) ((Map<?, ?>) candidates.get(0)).get("content"));
                    var parts = (java.util.List<?>) content.get("parts");
                    return ((Map<?, ?>) parts.get(0)).get("text").toString();
                }
                return "No result.";
            })
            .block();
    }
}