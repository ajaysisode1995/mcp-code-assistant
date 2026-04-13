package com.company.mcp.config;

import com.company.mcp.tools.*;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * MCP Server Configuration.
 *
 * <p>Registers all tool beans with the MCP server so they are
 * discoverable by AI clients (VS Code, Claude Desktop, Cursor, etc.).</p>
 *
 * <p>When a client connects via SSE to /sse, it receives the list of
 * available tools and can invoke them via /mcp/messages.</p>
 */
@Configuration
public class McpServerConfig {

    /**
     * Register all MCP tools with Spring AI's tool callback system.
     * Each @Tool annotated method in these beans becomes available
     * as an MCP tool that AI assistants can call.
     */
    @Bean
    public ToolCallbackProvider toolCallbackProvider(
            CodeReviewTool codeReviewTool,
            CodeGeneratorTool codeGeneratorTool,
            CodeExplainerTool codeExplainerTool,
            TestGeneratorTool testGeneratorTool,
            DocGeneratorTool docGeneratorTool,
            SqlAnalyzerTool sqlAnalyzerTool,
            CodeConverterTool codeConverterTool
    ) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(
                        codeReviewTool,
                        codeGeneratorTool,
                        codeExplainerTool,
                        testGeneratorTool,
                        docGeneratorTool,
                        sqlAnalyzerTool,
                        codeConverterTool
                )
                .build();
    }
}
