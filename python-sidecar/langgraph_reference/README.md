# Stage 04 — Python LangGraph Reference Prototype

本目录用于第 17 周与 Java `modules/stage04-multi-agent-graph`（Spring AI Alibaba Graph）进行双向对照实现：
- 使用 LangGraph `StateGraph` 构建等价的故障分诊 + 并行诊断 + 综合报告图；
- 使用 Checkpointer 持久化图状态，并通过 `interrupt()` / `Command(resume=...)` 实现 Human-in-the-Loop（HITL）人工审批恢复；
- 对比 Java 与 Python 在图编排开发体验、生态成熟度、类型安全与企业微服务集成上的取舍。
