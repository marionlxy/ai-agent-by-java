package com.marion.aiagent.stage00.config;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * OpenAI-compatible LLM configuration loaded from environment variables with `.env` fallback.
 * Never logs or exposes the raw API key in {@link #toString()}.
 */
public record LlmConfig(
        String baseUrl,
        String apiKey,
        String model,
        Duration timeout,
        int maxSteps
) {
    public static final String DEFAULT_BASE_URL = "https://api.deepseek.com/v1";
    public static final String DEFAULT_MODEL = "deepseek-chat";
    public static final int DEFAULT_TIMEOUT_SECONDS = 30;
    public static final int DEFAULT_MAX_STEPS = 8;

    private static final String PLACEHOLDER_KEY = "your-api-key-here";

    public LlmConfig {
        Objects.requireNonNull(baseUrl, "baseUrl must not be null");
        Objects.requireNonNull(model, "model must not be null");
        Objects.requireNonNull(timeout, "timeout must not be null");

        baseUrl = stripTrailingSlash(baseUrl.trim());
        if (baseUrl.isEmpty()) {
            throw new IllegalArgumentException("LLM_BASE_URL must not be blank");
        }
        model = model.trim();
        if (model.isEmpty()) {
            throw new IllegalArgumentException("LLM_MODEL must not be blank");
        }
        if (timeout.isZero() || timeout.isNegative()) {
            throw new IllegalArgumentException("LLM_TIMEOUT_SECONDS must be positive");
        }
        if (maxSteps < 1 || maxSteps > 50) {
            throw new IllegalArgumentException("AGENT_MAX_STEPS must be between 1 and 50");
        }
        apiKey = apiKey == null ? "" : apiKey.trim();
    }

    public static LlmConfig load() {
        Path dotEnv = resolveDefaultDotEnv();
        return loadFrom(System.getenv(), dotEnv);
    }

    public static LlmConfig loadFrom(Map<String, String> env, Path dotEnvPath) {
        Map<String, String> merged = new HashMap<>(parseDotEnv(dotEnvPath));
        if (env != null) {
            env.forEach((k, v) -> {
                if (v != null && !v.isBlank()) {
                    merged.put(k, v);
                }
            });
        }

        String baseUrl = merged.getOrDefault("LLM_BASE_URL", DEFAULT_BASE_URL);
        String apiKey = merged.getOrDefault("LLM_API_KEY", "");
        String model = merged.getOrDefault("LLM_MODEL", DEFAULT_MODEL);
        int timeoutSeconds = parsePositiveInt(merged.get("LLM_TIMEOUT_SECONDS"), DEFAULT_TIMEOUT_SECONDS);
        int maxSteps = parsePositiveInt(merged.get("AGENT_MAX_STEPS"), DEFAULT_MAX_STEPS);

        return new LlmConfig(baseUrl, apiKey, model, Duration.ofSeconds(timeoutSeconds), maxSteps);
    }

    public String chatCompletionsUri() {
        return baseUrl + "/chat/completions";
    }

    public boolean isApiKeyConfigured() {
        return !apiKey.isBlank() && !PLACEHOLDER_KEY.equalsIgnoreCase(apiKey);
    }

    public String maskedApiKey() {
        if (apiKey.isBlank()) {
            return "<NOT_SET>";
        }
        if (apiKey.length() <= 8) {
            return "****";
        }
        return apiKey.substring(0, 4) + "****" + apiKey.substring(apiKey.length() - 4);
    }

    @Override
    public String toString() {
        return "LlmConfig[baseUrl=%s, apiKey=%s, model=%s, timeout=%ss, maxSteps=%d]"
                .formatted(baseUrl, maskedApiKey(), model, timeout.toSeconds(), maxSteps);
    }

    private static Path resolveDefaultDotEnv() {
        Path current = Path.of(".env");
        if (Files.exists(current)) {
            return current;
        }
        Path repoRoot = Path.of("..", "..", ".env");
        return Files.exists(repoRoot) ? repoRoot : current;
    }

    static Map<String, String> parseDotEnv(Path path) {
        Map<String, String> values = new HashMap<>();
        if (path == null || !Files.exists(path)) {
            return values;
        }
        try {
            List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
            for (String rawLine : lines) {
                String line = rawLine.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }
                int eq = line.indexOf('=');
                if (eq <= 0) {
                    continue;
                }
                String key = line.substring(0, eq).trim();
                String value = stripQuotes(line.substring(eq + 1).trim());
                if (!key.isEmpty()) {
                    values.put(key, value);
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read .env file at " + path, e);
        }
        return values;
    }

    private static String stripQuotes(String value) {
        if (value.length() >= 2) {
            char first = value.charAt(0);
            char last = value.charAt(value.length() - 1);
            if ((first == '"' && last == '"') || (first == '\'' && last == '\'')) {
                return value.substring(1, value.length() - 1);
            }
        }
        return value;
    }

    private static String stripTrailingSlash(String url) {
        String normalized = url;
        while (normalized.endsWith("/")) {
            normalized = normalized.substring(0, normalized.length() - 1);
        }
        return normalized;
    }

    private static int parsePositiveInt(String raw, int fallback) {
        if (raw == null || raw.isBlank()) {
            return fallback;
        }
        return Integer.parseInt(raw.trim());
    }
}
