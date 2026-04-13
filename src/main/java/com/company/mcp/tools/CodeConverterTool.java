package com.company.mcp.tools;

import com.company.mcp.service.AiEngineService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

/**
 * MCP Tool: Code Converter.
 *
 * <p>Converts code from one programming language to another while
 * preserving logic, adding idiomatic patterns, and proper error handling.</p>
 */
@Component
public class CodeConverterTool {

    private static final Logger log = LoggerFactory.getLogger(CodeConverterTool.class);
    private final AiEngineService aiEngine;

    public CodeConverterTool(AiEngineService aiEngine) {
        this.aiEngine = aiEngine;
    }

    @Tool(name = "convert_code", description = """
            Convert source code from one programming language to another.
            Preserves logic and adds idiomatic patterns for the target language.
            Supports: Java, Python, JavaScript, TypeScript, Go, Rust, C#, C/C++.
            """)
    public String convertCode(
            @ToolParam(description = "The source code to convert") String code,
            @ToolParam(description = "Source language (e.g., 'java')") String fromLanguage,
            @ToolParam(description = "Target language (e.g., 'python')") String toLanguage
    ) {
        log.info("MCP Tool: convert_code | from={}, to={}, code_length={}", fromLanguage, toLanguage, code.length());

        String systemPrompt = """
                You are an expert polyglot programmer. Convert the code accurately.
                
                Rules:
                1. Preserve the exact same logic and behavior
                2. Use idiomatic patterns for the TARGET language
                3. Convert framework-specific code to the equivalent in the target ecosystem
                4. Add proper error handling for the target language
                5. Include equivalent imports/dependencies
                6. Add a comment at the top: "// Converted from [source] to [target]"
                7. Return ONLY the converted code
                """;

        String userPrompt = String.format(
                "Convert this %s code to %s:\n\n```%s\n%s\n```\n\nReturn only the converted %s code.",
                fromLanguage, toLanguage, fromLanguage, code, toLanguage
        );

        return aiEngine.generate(systemPrompt, userPrompt);
    }
}
