# ai-agent-by-java

> **10 年 Java 微服务/分布式老兵 → Java 主导的混合型 AI Agent 工程师（24 周体系化转型与实战 Monorepo）**

[![Java](https://img.shields.io/badge/Java-21%20LTS-orange.svg)](https://openjdk.org/)
[![Maven](https://img.shields.io/badge/Maven-3.9+-blue.svg)](https://maven.apache.org/)
[![Spring AI](https://img.shields.io/badge/Spring%20AI-Primary-green.svg)](https://spring.io/projects/spring-ai)
[![Python](https://img.shields.io/badge/Python-3.11%20%2B%20uv-3776AB.svg)](https://docs.astral.sh/uv/)
[![AI Ready](https://img.shields.io/badge/AI%20Charter-AGENTS.md-purple.svg)](./AGENTS.md)

---

## 为什么建这个仓库？

从 10 年 Java 后端转向 AI Agent，最大的误区是**丢掉 10 年工程护城河、从零和算法岗卷模型训练**；真正的优势路线是：
1. **先打破黑盒**：用纯 Java 21 手写第一个 SSE 流式调用与 ReAct + Tool Calling Agent Loop，彻底理解无框架底层原理。
2. **立足 Java 工程主阵地**：深耕 **Spring AI**（及 Spring AI Alibaba Graph / MCP Java SDK），并在 RAG/Memory 阶段横向对照 **LangChain4j**，不绑定单一框架。
3. **打通 Python + MCP 混合生态**：用 Python (`uv` + FastMCP / LangGraph) 构建跨语言工具 Server 与编排对照，成为能打通企业 Java 核心系统与前沿 AI 工具链的混合型工程师。
4. **用分布式工程经验降维打击**：把限流、熔断、可观测性（OpenTelemetry）、状态机持久化、人工审批（HITL）与评估体系（Evals）落到最终综合项目 **`ops-agent-platform`（微服务智能运维与研发协作多 Agent 平台）**。

---

## 给所有 AI 助手的入口（AI-Native Repository）

本仓库内置了**任何 AI 工具（Antigravity / Cursor / Claude Code / Codex / GitHub Copilot 等）都能直接读懂的纲领体系**：

| 文件 | 作用 |
| :--- | :--- |
| [`AGENTS.md`](./AGENTS.md) | **唯一事实源**：学习者画像、双模式协作协议（导师模式 / 结对构建模式）、技术规范与状态同步协议 |
| [`progress.yaml`](./progress.yaml) | **实时进度状态机**：由 AI 自动读写，换任何工具都能无缝接力上次进度 |
| [`roadmap/curriculum.yaml`](./roadmap/curriculum.yaml) | **机器可读课程大纲**：7 个阶段的核心概念、Java 类比映射与通关验收门槛（Exit Gates） |
| [`CLAUDE.md`](./CLAUDE.md) / [`.cursor/rules/project-charter.mdc`](./.cursor/rules/project-charter.mdc) / [`.github/copilot-instructions.md`](./.github/copilot-instructions.md) | 各主流 AI 工具自动加载的轻量入口（统一指向 `AGENTS.md`） |

> 💡 每次开启任意 AI 工具，只需输入 **`/status`** 或 **`/next`**，AI 就会读取 `progress.yaml` 并带你推进今天 1.5~2 小时的实战任务。详细协作方法见 [`docs/AI_WORKFLOW_GUIDE.md`](./docs/AI_WORKFLOW_GUIDE.md)。

---

## 24 周 7 阶段路线总览

| 阶段 | 周期 | 模块目录 | 核心主题 | 状态 |
| :--- | :--- | :--- | :--- | :--- |
| **Stage 00** | 第 1–2 周 | [`modules/stage00-raw-agent`](./modules/stage00-raw-agent) | 范式转换与无框架纯 Java 21 最小 Agent Loop | 🟡 进行中 |
| **Stage 01** | 第 3–5 周 | [`modules/stage01-spring-ai-core`](./modules/stage01-spring-ai-core) | Spring AI 核心、Advisors、Tool Calling 与多模型路由 | ⚪ 待开始 |
| **Stage 02** | 第 6–9 周 | [`modules/stage02-rag-and-memory`](./modules/stage02-rag-and-memory) | 企业级混合 RAG、记忆压缩与 LangChain4j 横向对照 | ⚪ 待开始 |
| **Stage 03** | 第 10–13 周 | [`modules/stage03-mcp-java-client`](./modules/stage03-mcp-java-client) + [`python-sidecar`](./python-sidecar) | MCP 协议、Python FastMCP Server 与 Java Client 跨语言协同 | ⚪ 待开始 |
| **Stage 04** | 第 14–17 周 | [`modules/stage04-multi-agent-graph`](./modules/stage04-multi-agent-graph) + [`python-sidecar`](./python-sidecar) | 多 Agent 编排、状态机持久化、HITL 与 LangGraph 对照 | ⚪ 待开始 |
| **Stage 05** | 第 18–20 周 | [`modules/stage05-evals-observability`](./modules/stage05-evals-observability) | 生产级工程化：Evals 评估、OTel 可观测性、安全与成本治理 | ⚪ 待开始 |
| **Stage 06** | 第 21–24 周 | [`capstone/ops-agent-platform`](./capstone/ops-agent-platform) | **Capstone**：分布式微服务智能运维与研发协作多 Agent 平台 | ⚪ 待开始 |

---

## 快速开始（Quickstart）

### 1. 环境要求
- JDK 21+ & Maven 3.9+
- Python 3.11+ & `uv`（Stage 03 起使用）
- 任意 OpenAI 兼容 API Key（推荐 DeepSeek / 通义千问 DashScope，也支持 OpenAI / Claude 代理 / 本地 Ollama）

### 2. 配置模型环境变量
```powershell
Copy-Item .env.example .env
# 编辑 .env 填入你的 LLM_BASE_URL / LLM_API_KEY / LLM_MODEL（.env 已被 .gitignore 忽略，绝不提交到 Git）
```

### 3. 编译与运行 Stage 00 环境校验
```powershell
mvn test
mvn -pl modules/stage00-raw-agent exec:java
```

---

## 核心文档导航
- 🗺️ [24 周详细转型路线图 (`docs/ROADMAP.md`)](./docs/ROADMAP.md)
- 🧭 [10 年 Java 微服务 → AI Agent 思维迁移地图 (`docs/JAVA_TO_AGENT_MAP.md`)](./docs/JAVA_TO_AGENT_MAP.md)
- 🤖 [与任意 AI 高效协作手册 (`docs/AI_WORKFLOW_GUIDE.md`)](./docs/AI_WORKFLOW_GUIDE.md)
- 🏗️ [Capstone 综合项目架构蓝图 (`docs/architecture/CAPSTONE_BLUEPRINT.md`)](./docs/architecture/CAPSTONE_BLUEPRINT.md)
- 📓 [学习日志 (`notes/learning-log.md`)](./notes/learning-log.md) | [架构决策记录 (`notes/adr/`)](./notes/adr/0001-tech-stack-and-repo-strategy.md)
