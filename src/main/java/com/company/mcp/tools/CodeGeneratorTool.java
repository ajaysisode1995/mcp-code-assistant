package com.company.mcp.tools;

import com.company.mcp.service.AiEngineService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

/**
 * MCP Tool: AI-Powered Code Generation.
 *
 * <p>Generates production-quality code from natural language descriptions.</p>
 */
@Component
public class CodeGeneratorTool {

    private static final Logger log = LoggerFactory.getLogger(CodeGeneratorTool.class);
    private final AiEngineService aiEngine;

    public CodeGeneratorTool(AiEngineService aiEngine) {
        this.aiEngine = aiEngine;
    }

    @Tool(name = "generate_code", description = """
            Generate production-quality code from a natural language description.
            Returns clean, documented, and tested code in the specified language.
            Supports: Java, Python, JavaScript, TypeScript, SQL, Go, Rust, C/C++, C#.
            """)
    public String generateCode(
            @ToolParam(description = "Description of what the code should do") String description,
            @ToolParam(description = "Programming language (java, python, javascript, etc.)") String language,
            @ToolParam(description = "Code type: 'class', 'function', 'api-endpoint', 'unit-test', 'full-file'") String codeType
    ) {
        log.info("MCP Tool: generate_code | language={}, type={}", language, codeType);

        String systemPrompt = """
                You are an expert software developer. Generate clean, production-quality code.
                
                Rules:
                1. Follow SOLID principles and clean code practices
                2. Add proper error handling
                3. Include JavaDoc/docstrings/comments
                4. Use idiomatic patterns for the target language
                5. Include input validation where appropriate
                6. Return ONLY the code — no explanations before or after
                """;

        String userPrompt = String.format(
                "Generate a %s %s that does the following:\n\n%s\n\nLanguage: %s\nReturn only the code.",
                language, codeType, description, language
        );

        return aiEngine.generate(systemPrompt, userPrompt);
    }
}
