package com.company.mcp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * Info controller for the MCP server — provides server metadata
 * and a list of available tools via REST (in addition to MCP protocol).
 */
@RestController
@RequestMapping("/api/v1/mcp")
public class McpInfoController {

    @GetMapping("/info")
    public ResponseEntity<Map<String, Object>> serverInfo() {
        return ResponseEntity.ok(Map.of(
                "name", "MCP Code Assistant Server",
                "version", "1.0.0",
                "protocol", "MCP (Model Context Protocol)",
                "transport", "SSE (Server-Sent Events)",
                "sseEndpoint", "/sse",
                "messageEndpoint", "/mcp/messages"
        ));
    }

    @GetMapping("/tools")
    public ResponseEntity<List<Map<String, String>>> listTools() {
        return ResponseEntity.ok(List.of(
                Map.of("name", "review_code",
                        "description", "AI-powered code review for bugs, security, performance"),
                Map.of("name", "generate_code",
                        "description", "Generate production-quality code from natural language"),
                Map.of("name", "explain_code",
                        "description", "Explain what code does in plain English"),
                Map.of("name", "generate_tests",
                        "description", "Generate comprehensive unit tests"),
                Map.of("name", "generate_docs",
                        "description", "Generate JavaDoc, README, API docs, or inline comments"),
                Map.of("name", "analyze_sql",
                        "description", "Analyze SQL for performance, security, and correctness"),
                Map.of("name", "convert_code",
                        "description", "Convert code between programming languages")
        ));
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of(
                "status", "UP",
                "server", "mcp-code-assistant",
                "version", "1.0.0"
        ));
    }
}
