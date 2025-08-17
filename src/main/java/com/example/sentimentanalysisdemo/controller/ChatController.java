package com.example.sentimentanalysisdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.sentimentanalysisdemo.service.Assistant;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
public class ChatController {
    private final Assistant assistant;

    @GetMapping("/analyze")
    public String analyzeSentiment(String userMessage) {
        return assistant.analyzeSentiment(userMessage).getValue();  
    }
}
