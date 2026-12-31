package com.marion.aiagent.stage00;

import com.marion.aiagent.stage00.config.LlmConfig;

/**
 * Stage 00 environment verification & exercise entry point.
 *
 * <p>Run from repository root:
 * <pre>
 *   mvn -pl modules/stage00-raw-agent exec:java
 * </pre>
 */
public final class Stage00Bootstrap {

    private Stage00Bootstrap() {
    }

    public static void main(String[] args) {
        LlmConfig config = LlmConfig.load();

        System.out.println("============================================================");
        System.out.println(" ai-agent-by-java | Stage 00: Zero-Framework Raw Agent");
        System.out.println("============================================================");
        System.out.println("Java Runtime : " + System.getProperty("java.version"));
        System.out.println("Endpoint     : " + config.chatCompletionsUri());
        System.out.println("Model        : " + config.model());
        System.out.println("API Key      : " + config.maskedApiKey());
        System.out.println("Timeout      : " + config.timeout().toSeconds() + "s");
        System.out.println("Max Steps    : " + config.maxSteps());
        System.out.println("------------------------------------------------------------");

        if (!config.isApiKeyConfigured()) {
            System.out.println("[ACTION REQUIRED] Copy `.env.example` to `.env` and set LLM_API_KEY.");
            System.out.println("Supported providers: DeepSeek, Qwen (DashScope), OpenAI, or local Ollama.");
        } else {
            System.out.println("[READY] Environment verified! Open your AI assistant and type `/next` to start:");
            System.out.println("  Exercise 00-1: Pure Java 21 HttpClient Chat Completion + SSE Streaming");
            System.out.println("  Exercise 00-2: Structured Output (JSON Schema) + Validation Retry");
            System.out.println("  Exercise 00-3: Hand-written ReAct + Function Calling Agent Loop");
        }
        System.out.println("============================================================");
    }
}
