# Stage 01 — Spring AI 核心工程与上下文基础（第 3–5 周）

> **前置条件**：通过 `stage00` 全部 Exit Gate。进入本阶段时，在根目录 `pom.xml` 取消 `<module>modules/stage01-spring-ai-core</module>` 的注释并初始化本模块 `pom.xml`。

## 核心目标
- 吃透 Spring AI `ChatClient`、`PromptTemplate`、`BeanOutputConverter` 与 `@Tool` / `ToolCallback`。
- 掌握 **Advisors 拦截器链**（类比 Spring AOP / Gateway Filter），手写耗时监控、Token 统计与上下文预算保护。
- 实现基于 OpenAI 兼容协议的**多模型路由**（配置文件切换 DeepSeek / Qwen / OpenAI / Ollama）及 SSE 流式 Web API。

## 关键验收点（见 `roadmap/curriculum.yaml`）
- 仅通过配置切换 ≥ 2 个模型提供商。
- 自定义 Advisor 记录延迟/Token 用量并拦截超限 Prompt。
- 暴露 ≥ 3 个领域工具并通过 Mock `ChatModel` 单元测试覆盖。
