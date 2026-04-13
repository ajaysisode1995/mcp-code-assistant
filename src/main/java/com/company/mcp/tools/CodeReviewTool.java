package com.company.mcp.tools;

import com.company.mcp.service.AiEngineService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

/**
 * MCP Tool: AI-Powered Code Review.
 *
 * <p>Analyzes code for bugs, security issues, performance problems,
 * and style violations. Returns structured feedback.</p>
 */
@Component
public class CodeReviewTool {

    private static final Logger log = LoggerFactory.getLogger(CodeReviewTool.class);
    private final AiEngineService aiEngine;

    public CodeReviewTool(AiEngineService aiEngine) {
        this.aiEngine = aiEngine;
    }

    @Tool(name = "review_code", description = """
            Review source code for bugs, security issues, performance problems, and best practice violations.
            Returns structured feedback with severity levels (CRITICAL, WARNING, INFO) and fix suggestions.
            Supports: Java, Python, JavaScript, TypeScript, SQL, Go, Rust, C/C++, C#.
            """)
    public String reviewCode(
            @ToolParam(description = "The source code to review") String code,
            @ToolParam(description = "Programming language (java, python, javascript, etc.)") String language,
            @ToolParam(description = "Focus area: 'all', 'security', 'performance', 'bugs', 'style'") String focus
    ) {
        log.info("MCP Tool: review_code | language={}, focus={}, code_length={}", language, focus, code.length());

        String systemPrompt = """
                You are a senior code reviewer with 15+ years of experience.
                Review the given code and provide structured feedback.
                
                Format your response EXACTLY as:
                
                ## Code Review Summary
                **Language:** [language]
                **Overall Quality:** [GOOD/NEEDS_IMPROVEMENT/CRITICAL_ISSUES]
                
                ## Issues Found
                
                ### 🔴 CRITICAL
                - [issue description] → **Fix:** [suggestion]
                
                ### 🟡 WARNING
                - [issue description] → **Fix:** [suggestion]
                
                ### 🔵 INFO
                - [improvement suggestion]
                
                ## Positive Aspects
                - [what's done well]
                
                If no issues found in a category, write "None found."
                """;

        String userPrompt = String.format(
                "Review this %s code. Focus: %s\n\n```%s\n%s\n```",
                language, focus, language, code
        );

        return aiEngine.generate(systemPrompt, userPrompt);
    }
}
