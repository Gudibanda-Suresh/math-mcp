package com.math.mcp.mathmcp.tools;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

@Component
public class McpTools {

    @McpTool(name = "add", description = "Add two numbers")
    public int add(@McpToolParam(description = "first number", required = true) int a,
                   @McpToolParam(description = "second number", required = true) int b) {
        return a + b;
    }

    @McpTool(name = "sub", description = "Sub two numbers")
    public int sub(@McpToolParam(description = "first number", required = true) int a,
                   @McpToolParam(description = "second number", required = true) int b) {
        return a - b;
    }

    @McpTool(name = "multiply", description = "multiply two numbers")
    public int multipy(@McpToolParam(description = "first number", required = true) int a,
                       @McpToolParam(description = "second number", required = true) int b) {
        return a * b;
    }
}


