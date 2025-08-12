package com.example.mentalhealth.dto;

public class HelloResponse {
    private String message;

    public HelloResponse(String message) {
        this.message = message;
    }

    // Getter only (no need for setter here)
    public String getMessage() {
        return message;
    }
}
