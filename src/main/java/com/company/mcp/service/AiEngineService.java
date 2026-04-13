package com.company.mcp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.stereotype.Service;

/**
 * Core AI service that powers all MCP tools.
 * Handles communication with Ollama and prompt engineering.
 */
@Service
public class AiEngineService {

    private static final Logger log = LoggerFactory.getLogger(AiEngineService.class);
    private final ChatClient chatClient;

    public AiEngineService(OllamaChatModel ollamaChatModel, ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    /**
     * Send a prompt with a system instruction and get AI response.
     */
    public String generate(String systemPrompt, String userPrompt) {
        log.debug("AI request: system={} chars, user={} chars",
                systemPrompt.length(), userPrompt.length());
        long start = System.currentTimeMillis();

        String response = chatClient.prompt()
                .system(systemPrompt)
                .user(userPrompt)
                .call()
                .content();

        long elapsed = System.currentTimeMillis() - start;
        log.info("AI response generated in {} ms ({} chars)", elapsed,
                response != null ? response.length() : 0);

        return response != null ? response : "No response generated.";
    }

    /**
     * Simple single-prompt call.
     */
    public String generate(String prompt) {
        return generate("You are an expert software engineer.", prompt);
    }
}
