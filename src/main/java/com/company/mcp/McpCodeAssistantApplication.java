package com.company.mcp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * MCP Code Assistant Server — Entry Point.
 *
 * <p>This application exposes AI-powered developer tools via the
 * Model Context Protocol (MCP), allowing any compatible AI assistant
 * (VS Code Copilot, Claude Desktop, Cursor, etc.) to use our tools.</p>
 *
 * <p>Available MCP Tools:</p>
 * <ul>
 *   <li><b>review_code</b> — AI-powered code review</li>
 *   <li><b>generate_code</b> — Generate code from description</li>
 *   <li><b>explain_code</b> — Explain what code does</li>
 *   <li><b>generate_tests</b> — Generate unit tests for code</li>
 *   <li><b>generate_docs</b> — Generate JavaDoc/documentation</li>
 *   <li><b>analyze_sql</b> — Analyze and optimize SQL queries</li>
 *   <li><b>convert_code</b> — Convert code between languages</li>
 * </ul>
 */
@SpringBootApplication
public class McpCodeAssistantApplication {

    public static void main(String[] args) {
        SpringApplication.run(McpCodeAssistantApplication.class, args);
    }
}
