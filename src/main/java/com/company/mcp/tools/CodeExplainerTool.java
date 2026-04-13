package com.company.mcp.tools;

import com.company.mcp.service.AiEngineService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

/**
 * MCP Tool: Code Explanation.
 *
 * <p>Explains what a piece of code does in plain English,
 * with varying levels of detail.</p>
 */
@Component
public class CodeExplainerTool {

    private static final Logger log = LoggerFactory.getLogger(CodeExplainerTool.class);
    private final AiEngineService aiEngine;

    public CodeExplainerTool(AiEngineService aiEngine) {
        this.aiEngine = aiEngine;
    }

    @Tool(name = "explain_code", description = """
            Explain what a piece of code does in plain English.
            Choose detail level: 'brief' (1-2 sentences), 'detailed' (paragraph with line-by-line), 
            or 'beginner' (explains like teaching a junior developer).
            """)
    public String explainCode(
            @ToolParam(description = "The source code to explain") String code,
            @ToolParam(description = "Programming language") String language,
            @ToolParam(description = "Detail level: 'brief', 'detailed', or 'beginner'") String detailLevel
    ) {
        log.info("MCP Tool: explain_code | language={}, detail={}, code_length={}", language, detailLevel, code.length());

        String systemPrompt = switch (detailLevel.toLowerCase()) {
            case "brief" -> "Explain the code in 1-2 concise sentences. Be direct.";
            case "beginner" -> """
                    Explain the code as if teaching a junior developer. 
                    Use simple language, explain each concept, and give analogies where helpful.
                    """;
            default -> """
                    Explain the code in detail:
                    1. **Purpose**: What does this code do overall?
                    2. **Step-by-Step**: Walk through the logic line by line
                    3. **Key Concepts**: Highlight important patterns or algorithms used
                    4. **Inputs/Outputs**: What does it take and return?
                    """;
        };

        String userPrompt = String.format("Explain this %s code:\n\n```%s\n%s\n```", language, language, code);

        return aiEngine.generate(systemPrompt, userPrompt);
    }
}
