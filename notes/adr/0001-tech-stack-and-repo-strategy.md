# ADR-0001: 技术栈路线、多工具 AI 纲领与 Monorepo 仓库策略

- **状态**：已采纳（Accepted）
- **日期**：2026-12-31
- **背景**：10 年 Java 微服务/分布式工程师，在职每天 1.5–2 小时，计划用 24 周体系化转型为 AI Agent 工程师。

---

## 决策内容

1. **Java 主导 + Python 协同的混合技术栈**
   - **Stage 00 零框架起步**：仅使用 JDK 21 `java.net.http.HttpClient` + Jackson，确保完全掌握 LLM 无状态协议、SSE 流式输出、JSON Schema 与 Tool Calling 循环本质。
   - **Java 主线采用 Spring AI（含 Spring AI Alibaba Graph / MCP Java SDK）**：与 10 年 Spring Boot / Spring Cloud 工程体系天然融合，最贴合国内及海外企业级 Java AI 落地需求。
   - **Stage 02 横向对照 LangChain4j**：避免框架锁定，理解声明式 `AiServices` 与 Spring AI `ChatClient` 的设计取舍。
   - **Python 侧聚焦 MCP Server（`uv` + FastMCP）与 LangGraph 对照**：发挥 Python 在工具生态与图编排标准上的优势，通过 MCP 协议与 Java 核心控制面解耦协同。

2. **统一 OpenAI 兼容协议接入模型**
   - 所有模块通过 `LLM_BASE_URL` / `LLM_API_KEY` / `LLM_MODEL` 注入配置，默认兼容 DeepSeek、通义千问（DashScope）、OpenAI 及本地 Ollama，兼顾学习成本与全球模型可移植性。

3. **一体化学习与实战 Monorepo + 通用 AI 纲领（`AGENTS.md` + `progress.yaml`）**
   - 将路线图、ADR、学习日志、分阶段 Java Maven 模块、Python Sidecar 和 Capstone 放在同一仓库管理，避免多仓库上下文割裂。
   - 以 `AGENTS.md` 为唯一事实源，搭配 `CLAUDE.md` / `.cursor/rules/project-charter.mdc` / `.github/copilot-instructions.md` 兼容入口和机器可读 `progress.yaml`，实现任意 AI 编程工具开箱即读、状态自动接力。

4. **前期无 Docker 强依赖**
   - 当前本地环境（JDK 21 / Maven 3.9 / Python 3.11 / `uv` / Node 24）尚未安装 Docker；Stage 00–03 优先采用纯内存/嵌入式存储与本地文件，降低起步摩擦，容器化作为后期可选增强。

---

## 权衡与后果

- **正面**：零环境阻塞、每天 1.5 小时高信噪比产出、10 年 Java 经验最大化复用、任何 AI 工具都能稳定协作。
- **代价**：Monorepo 同时包含 Maven 与 Python `uv` 两套构建体系，需要通过清晰的目录边界（`modules/` vs `python-sidecar/` vs `capstone/`）和规范文档保持整洁。
