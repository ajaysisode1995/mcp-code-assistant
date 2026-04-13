FROM eclipse-temurin:21-jre-alpine

LABEL maintainer="AI Platform Team <ai-team@company.com>"
LABEL description="MCP Code Assistant Server"
LABEL version="1.0.0"

WORKDIR /app
COPY target/mcp-code-assistant-1.0.0-SNAPSHOT.jar app.jar

RUN addgroup -S appgroup && adduser -S appuser -G appgroup
USER appuser

HEALTHCHECK --interval=30s --timeout=10s --retries=3 \
  CMD wget --quiet --tries=1 --spider http://localhost:8090/api/v1/mcp/health || exit 1

EXPOSE 8090

ENTRYPOINT ["java", "-jar", "app.jar", \
  "-XX:+UseContainerSupport", \
  "-XX:MaxRAMPercentage=75.0"]
