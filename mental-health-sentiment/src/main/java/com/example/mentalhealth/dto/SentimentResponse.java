package com.example.mentalhealth.dto;

public class SentimentResponse {
    private String mood;
    private double confidence;
    private String suggestion;
    private String quote;

    public SentimentResponse(String mood, double confidence, String suggestion, String quote) {
        this.mood = mood;
        this.confidence = confidence;
        this.suggestion = suggestion;
        this.quote = quote;
    }

    public String getMood() { return mood; }
    public double getConfidence() { return confidence; }
    public String getSuggestion() { return suggestion; }
    public String getQuote() { return quote; }
}