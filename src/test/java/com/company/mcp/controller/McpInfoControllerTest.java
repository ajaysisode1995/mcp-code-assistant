package com.company.mcp.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(McpInfoController.class)
class McpInfoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void serverInfo_ShouldReturnMetadata() throws Exception {
        mockMvc.perform(get("/api/v1/mcp/info"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("MCP Code Assistant Server"))
                .andExpect(jsonPath("$.version").value("1.0.0"))
                .andExpect(jsonPath("$.transport").value("SSE (Server-Sent Events)"));
    }

    @Test
    void listTools_ShouldReturn7Tools() throws Exception {
        mockMvc.perform(get("/api/v1/mcp/tools"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(7))
                .andExpect(jsonPath("$[0].name").value("review_code"))
                .andExpect(jsonPath("$[6].name").value("convert_code"));
    }

    @Test
    void health_ShouldReturnUp() throws Exception {
        mockMvc.perform(get("/api/v1/mcp/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }
}
