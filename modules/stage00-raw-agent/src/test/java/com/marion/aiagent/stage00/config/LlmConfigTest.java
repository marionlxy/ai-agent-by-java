package com.marion.aiagent.stage00.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LlmConfigTest {

    @Test
    void loadsDefaultsWhenEnvAndDotEnvAreMissing(@TempDir Path tempDir) {
        LlmConfig config = LlmConfig.loadFrom(Map.of(), tempDir.resolve(".env"));

        assertEquals(LlmConfig.DEFAULT_BASE_URL, config.baseUrl());
        assertEquals(LlmConfig.DEFAULT_MODEL, config.model());
        assertEquals(Duration.ofSeconds(LlmConfig.DEFAULT_TIMEOUT_SECONDS), config.timeout());
        assertEquals(LlmConfig.DEFAULT_MAX_STEPS, config.maxSteps());
        assertFalse(config.isApiKeyConfigured());
        assertEquals("<NOT_SET>", config.maskedApiKey());
    }

    @Test
    void parsesDotEnvAndAppliesEnvPrecedence(@TempDir Path tempDir) throws IOException {
        Path dotEnv = tempDir.resolve(".env");
        Files.writeString(dotEnv, """
                # Comment line
                LLM_BASE_URL="https://dashscope.aliyuncs.com/compatible-mode/v1/"
                LLM_API_KEY='sk-1234567890abcdef'
                LLM_MODEL=qwen-plus
                LLM_TIMEOUT_SECONDS=45
                AGENT_MAX_STEPS=10
                """);

        LlmConfig config = LlmConfig.loadFrom(
                Map.of("LLM_MODEL", "deepseek-chat"),
                dotEnv
        );

        assertEquals("https://dashscope.aliyuncs.com/compatible-mode/v1", config.baseUrl());
        assertEquals("https://dashscope.aliyuncs.com/compatible-mode/v1/chat/completions", config.chatCompletionsUri());
        assertEquals("deepseek-chat", config.model());
        assertEquals(Duration.ofSeconds(45), config.timeout());
        assertEquals(10, config.maxSteps());
        assertTrue(config.isApiKeyConfigured());
        assertEquals("sk-1****cdef", config.maskedApiKey());
        assertFalse(config.toString().contains("sk-1234567890abcdef"));
    }

    @Test
    void rejectsPlaceholderKeyAndInvalidGuardrails() {
        LlmConfig placeholder = new LlmConfig(
                "https://api.deepseek.com/v1",
                "your-api-key-here",
                "deepseek-chat",
                Duration.ofSeconds(10),
                5
        );
        assertFalse(placeholder.isApiKeyConfigured());

        assertThrows(IllegalArgumentException.class, () ->
                new LlmConfig("https://api.deepseek.com/v1", "sk-test", "m", Duration.ZERO, 5));
        assertThrows(IllegalArgumentException.class, () ->
                new LlmConfig("https://api.deepseek.com/v1", "sk-test", "m", Duration.ofSeconds(5), 0));
    }
}
