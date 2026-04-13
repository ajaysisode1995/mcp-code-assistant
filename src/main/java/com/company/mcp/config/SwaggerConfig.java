package com.company.mcp.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI / Swagger configuration for the MCP server's REST endpoints.
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("MCP Code Assistant Server")
                        .version("1.0.0")
                        .description("AI-powered MCP server exposing developer tools: "
                                + "code review, generation, testing, documentation, SQL analysis, "
                                + "and code conversion. Connects to any MCP-compatible AI assistant.")
                        .contact(new Contact()
                                .name("AI Platform Team")
                                .email("ai-team@company.com")));
    }
}
