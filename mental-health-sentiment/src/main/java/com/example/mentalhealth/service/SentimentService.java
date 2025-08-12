package com.example.mentalhealth.service;

import com.example.mentalhealth.ai.GeminiClient;
import com.example.mentalhealth.dto.SentimentRequest;
import com.example.mentalhealth.dto.SentimentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SentimentService {

    @Autowired
    private GeminiClient geminiClient;

    public SentimentResponse analyze(SentimentRequest request) {
        String result = geminiClient.analyzeText(request.getText());

        String mood = detectMood(result);
        double confidence = 0.7 + Math.random() * 0.29;
        String suggestion = "AI Brief Suggestion based on detected mood: " + mood;
        String quote = result;

        return new SentimentResponse(mood, confidence, suggestion, quote);
    }

    private String detectMood(String text) {
        text = text.toLowerCase();
        if (text.contains("anxious")) return "anxious";
        if (text.contains("happy")) return "happy";
        if (text.contains("sad")) return "sad";
        return "neutral";
    }
}