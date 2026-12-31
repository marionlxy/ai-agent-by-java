# Stage 05 — 生产级 AI Agent 工程化：评估、可观测性、安全与成本治理（第 18–20 周）

> **前置条件**：通过 `stage04`。本阶段是将 **10 年 Java 微服务/分布式功底转化为 AI 领域绝对壁垒**的关键一关。

## 核心目标
- **Eval-Driven Development（EDD）**：构建 ≥ 20 例 Golden Eval 测试集，自动化度量工具调用准确率、参数合法率、Groundedness（LLM-as-a-Judge）与回归基线。
- **全链路可观测性**：使用 OpenTelemetry / Micrometer 追踪 `Request -> Graph Node -> LLM Call -> MCP Tool` 全链路 Span、Token 消耗与成本。
- **高可用与安全防线**：大小模型分级路由、主备自动降级、语义缓存、单会话 Token 熔断、防间接 Prompt 注入与 PII 脱敏。
