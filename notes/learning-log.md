# Learning Log（学习与复盘日志）

> 本文件记录 24 周转型过程中的关键实践、思维突破与踩坑复盘。
> 每次结束学习输入 `/handoff` 时，AI 助手会自动在此追加新条目。

---

## 2026-12-31 | Bootstrap — 仓库与 AI 纲领初始化

- **当前阶段**：`stage00`（准备起步）
- **完成事项**：
  - 明确转型定位：**Java 主导的混合型 AI Agent 工程师**（发挥 10 年 Java 微服务/分布式架构优势，主线 Spring AI + LangChain4j 对照 + Python MCP/LangGraph 协同）。
  - 建立通用 AI 纲领体系：`AGENTS.md`（唯一事实源）+ 多工具入口 + `progress.yaml` + `roadmap/curriculum.yaml`。
  - 搭建可编译的 JDK 21 / Maven 3.9 多模块工程骨架与 Python `uv` Sidecar 骨架。
- **核心认知确立**：
  - 不走算法炼丹路线，走**企业级 AI Agent 工程架构路线**。
  - 前两周坚持**零 AI 框架**，用纯 Java 21 `HttpClient` 手写 SSE 流式调用与 ReAct Tool Calling 循环，彻底打破黑盒。
- **下一步行动**：
  - 复制 `.env.example` 为 `.env`，配置 DeepSeek / 通义千问 / OpenAI / Ollama 任意一个 OpenAI 兼容模型；
  - 运行 `Stage00Bootstrap` 验证环境，开始实现 Exercise 00-1（纯 Java 21 `HttpClient` 调 LLM + SSE 流式解析）。
