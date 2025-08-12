package com.example.mentalhealth.controller;

import com.example.mentalhealth.dto.SentimentRequest;
import com.example.mentalhealth.dto.SentimentResponse;
import com.example.mentalhealth.service.SentimentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class SentimentController {

    @Autowired
    private SentimentService sentimentService;

    @PostMapping("/analyze")
    public ResponseEntity<SentimentResponse> analyze(@Valid @RequestBody SentimentRequest request) {
        return ResponseEntity.ok(sentimentService.analyze(request));
    }
}