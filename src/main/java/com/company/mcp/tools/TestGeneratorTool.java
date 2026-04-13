package com.company.mcp.tools;

import com.company.mcp.service.AiEngineService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

/**
 * MCP Tool: Unit Test Generator.
 *
 * <p>Generates comprehensive unit tests for given source code.</p>
 */
@Component
public class TestGeneratorTool {

    private static final Logger log = LoggerFactory.getLogger(TestGeneratorTool.class);
    private final AiEngineService aiEngine;

    public TestGeneratorTool(AiEngineService aiEngine) {
        this.aiEngine = aiEngine;
    }

    @Tool(name = "generate_tests", description = """
            Generate comprehensive unit tests for the provided source code.
            Generates tests using the appropriate framework (JUnit 5 for Java, pytest for Python, 
            Jest for JavaScript/TypeScript). Covers happy paths, edge cases, and error scenarios.
            """)
    public String generateTests(
            @ToolParam(description = "The source code to generate tests for") String code,
            @ToolParam(description = "Programming language (java, python, javascript, typescript)") String language,
            @ToolParam(description = "Test framework: 'junit5', 'pytest', 'jest', 'auto' (auto-detect)") String framework
    ) {
        log.info("MCP Tool: generate_tests | language={}, framework={}", language, framework);

        String systemPrompt = """
                You are an expert test engineer. Generate comprehensive unit tests.
                
                Rules:
                1. Cover happy paths, edge cases, null inputs, and error scenarios
                2. Use descriptive test method names (should_DoX_When_Y pattern for Java)
                3. Use AAA pattern: Arrange, Act, Assert
                4. Mock external dependencies
                5. Add comments explaining what each test verifies
                6. Return ONLY the test code — no explanations
                """;

        String resolvedFramework = "auto".equalsIgnoreCase(framework)
                ? detectFramework(language) : framework;

        String userPrompt = String.format(
                "Generate unit tests for this %s code using %s framework:\n\n```%s\n%s\n```\n\nReturn only the test file code.",
                language, resolvedFramework, language, code
        );

        return aiEngine.generate(systemPrompt, userPrompt);
    }

    private String detectFramework(String language) {
        return switch (language.toLowerCase()) {
            case "java" -> "JUnit 5 with Mockito";
            case "python" -> "pytest";
            case "javascript", "typescript" -> "Jest";
            case "go" -> "testing (standard library)";
            case "rust" -> "built-in #[test]";
            case "csharp", "c#" -> "xUnit";
            default -> "appropriate framework";
        };
    }
}
