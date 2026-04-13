package com.company.mcp.tools;

import com.company.mcp.service.AiEngineService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

/**
 * MCP Tool: SQL Analyzer.
 *
 * <p>Analyzes SQL queries for performance, correctness, and security.
 * Can also convert between SQL dialects.</p>
 */
@Component
public class SqlAnalyzerTool {

    private static final Logger log = LoggerFactory.getLogger(SqlAnalyzerTool.class);
    private final AiEngineService aiEngine;

    public SqlAnalyzerTool(AiEngineService aiEngine) {
        this.aiEngine = aiEngine;
    }

    @Tool(name = "analyze_sql", description = """
            Analyze a SQL query for performance issues, correctness, and security vulnerabilities.
            Can also suggest index optimizations and rewrite queries for better performance.
            Supports: MySQL, PostgreSQL, Oracle, SQL Server, SQLite.
            """)
    public String analyzeSql(
            @ToolParam(description = "The SQL query to analyze") String sql,
            @ToolParam(description = "SQL dialect: 'mysql', 'postgresql', 'oracle', 'sqlserver', 'sqlite'") String dialect,
            @ToolParam(description = "Analysis type: 'performance', 'security', 'correctness', 'all'") String analysisType
    ) {
        log.info("MCP Tool: analyze_sql | dialect={}, analysis={}", dialect, analysisType);

        String systemPrompt = """
                You are a senior database engineer. Analyze the SQL query and provide:
                
                ## Query Analysis
                **Dialect:** [dialect]
                **Complexity:** [LOW/MEDIUM/HIGH]
                
                ## Performance Issues
                - [issue] → **Optimization:** [suggestion]
                - **Estimated Impact:** [how much faster]
                
                ## Security Issues
                - [SQL injection risks, data exposure, etc.]
                
                ## Suggested Indexes
                ```sql
                CREATE INDEX ...
                ```
                
                ## Optimized Query
                ```sql
                [rewritten query if applicable]
                ```
                
                If no issues found, state "Query looks good."
                """;

        String userPrompt = String.format(
                "Analyze this %s query (focus: %s):\n\n```sql\n%s\n```",
                dialect, analysisType, sql
        );

        return aiEngine.generate(systemPrompt, userPrompt);
    }
}
