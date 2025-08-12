package com.example.mentalhealth.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class SentimentRequest {
    // Getters and Setters
    @NotBlank
    @Size(min = 1, max = 1000)
    private String text;

    private String emojiMood;

    @Min(1)
    @Max(10)
    private Integer sleepQuality;

    @Min(1)
    @Max(10)
    private Integer energyLevel;

    @Min(1)
    @Max(10)
    private Integer stressLevel;

}