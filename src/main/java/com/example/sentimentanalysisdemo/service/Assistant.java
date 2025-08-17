package com.example.sentimentanalysisdemo.service;

import dev.langchain4j.service.UserMessage;

public interface Assistant {
    @UserMessage("Analyze sentiment of {{userMessage}}")
    public Sentiment analyzeSentiment(String userMessage);
}
