# MCP Code Assistant Server

AI-powered MCP server that adds code assistant capabilities to **any IDE or AI tool**.

## 🚀 Quick Start

```bash
# 1. Start Ollama
ollama serve && ollama pull llama3

# 2. Run MCP Server
cd mcp-code-assistant
./mvnw spring-boot:run

# 3. Verify
curl http://localhost:8090/api/v1/mcp/tools
```

## 🔌 Connect to VS Code

Create `.vscode/mcp.json` in any project:
```json
{
    "mcpServers": {
        "code-assistant": { "url": "http://localhost:8090/sse" }
    }
}
```

## 🛠️ Available Tools (7)

| Tool | Description |
|------|-------------|
| `review_code` | AI code review (bugs, security, performance) |
| `generate_code` | Generate code from English description |
| `explain_code` | Explain what code does |
| `generate_tests` | Generate unit tests (JUnit, pytest, Jest) |
| `generate_docs` | Generate JavaDoc, README, API docs |
| `analyze_sql` | Analyze SQL for performance & security |
| `convert_code` | Convert between programming languages |

## 📁 Project Structure
```
mcp-code-assistant/
├── pom.xml
├── Dockerfile
├── client-configs/               ← Ready-to-use IDE configs
│   ├── vscode-mcp-settings.json
│   ├── claude-desktop-config.json
│   └── cursor-mcp-config.json
├── docs/
│   └── MCP_PROJECT_DOCUMENTATION.md  ← Full managerial docs
└── src/main/java/com/company/mcp/
    ├── McpCodeAssistantApplication.java
    ├── config/
    │   ├── McpServerConfig.java      ← Tool registration
    │   └── SwaggerConfig.java
    ├── controller/
    │   └── McpInfoController.java    ← REST info endpoints
    ├── service/
    │   └── AiEngineService.java      ← Core AI engine
    └── tools/                        ← MCP Tools (one per file)
        ├── CodeReviewTool.java
        ├── CodeGeneratorTool.java
        ├── CodeExplainerTool.java
        ├── TestGeneratorTool.java
        ├── DocGeneratorTool.java
        ├── SqlAnalyzerTool.java
        └── CodeConverterTool.java
```

## 📚 Documentation
See [docs/MCP_PROJECT_DOCUMENTATION.md](docs/MCP_PROJECT_DOCUMENTATION.md) for full managerial docs.
