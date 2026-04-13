package com.company.mcp.tools;

import com.company.mcp.service.AiEngineService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

/**
 * MCP Tool: Documentation Generator.
 *
 * <p>Generates JavaDoc, README, API docs, or inline comments for code.</p>
 */
@Component
public class DocGeneratorTool {

    private static final Logger log = LoggerFactory.getLogger(DocGeneratorTool.class);
    private final AiEngineService aiEngine;

    public DocGeneratorTool(AiEngineService aiEngine) {
        this.aiEngine = aiEngine;
    }

    @Tool(name = "generate_docs", description = """
            Generate documentation for source code. 
            Types: 'javadoc' (inline JavaDoc/docstrings), 'readme' (README.md for the project),
            'api-doc' (REST API documentation), 'inline' (add inline comments to code).
            """)
    public String generateDocs(
            @ToolParam(description = "The source code to document") String code,
            @ToolParam(description = "Programming language") String language,
            @ToolParam(description = "Doc type: 'javadoc', 'readme', 'api-doc', 'inline'") String docType
    ) {
        log.info("MCP Tool: generate_docs | language={}, type={}", language, docType);

        String systemPrompt = switch (docType.toLowerCase()) {
            case "javadoc" -> """
                    Add comprehensive JavaDoc/docstring comments to every class, method, and field.
                    Include @param, @return, @throws tags. Be professional and concise.
                    Return the FULL code with documentation added.
                    """;
            case "readme" -> """
                    Generate a professional README.md for this code/project.
                    Include: Description, Installation, Usage, API Reference, Examples, License.
                    Use proper Markdown formatting.
                    """;
            case "api-doc" -> """
                    Generate REST API documentation for this code.
                    Include: Endpoint, Method, Request Body, Response, Error Codes, Examples.
                    Format as clean Markdown.
                    """;
            default -> """
                    Add helpful inline comments explaining the logic.
                    Don't over-comment obvious things. Focus on the WHY, not the WHAT.
                    Return the FULL code with comments added.
                    """;
        };

        String userPrompt = String.format(
                "Generate %s documentation for this %s code:\n\n```%s\n%s\n```",
                docType, language, language, code
        );

        return aiEngine.generate(systemPrompt, userPrompt);
    }
}
