# 10 年 Java 开发者转型 AI Agent 工程师：24 周详细路线图

> **目标画像**：Java 主导的混合型 AI Agent 工程师（Java 工程与分布式架构为护城河 + Spring AI 主线 + LangChain4j 对照 + Python/MCP/LangGraph 协同）
> **投入节奏**：每天 1.5–2 小时（每周约 10–14 小时），24 周总投入约 240–330 小时。
> **核心原则**：**先原理后框架 → 先单 Agent 后多 Agent → 先确定性工程护栏再放权自主决策 → 全程评估驱动（Eval-Driven）**。

---

## 一、给 10 年 Java 工程师的 4 个反直觉认知（起步必读）

1. **不要先学 PyTorch / 微调 / 论文复现**：95% 企业级 AI Agent 岗位缺的是能把不稳定模型包装成**稳定、可控、可观测、低成本、可审计系统**的工程架构师，而不是炼丹师。
2. **不要一上来就套重框架**：直接用 Spring AI 或 LangGraph 写 Demo 很容易跑通，但一旦线上出现死循环、上下文污染、工具参数错乱、流式中断，你根本不知道底层发生了什么。**前 2 周必须用纯 Java 21 `HttpClient` 手写完一个最小 Agent Loop**。
3. **Agent 不是“越自主越好”**：生产系统里，能用确定性 Java 代码和工作流（Workflow）解决的步骤，绝不交给 LLM 自由发挥。真正优秀的 Agent 架构是**确定性控制面（Java） + 概率性推理节点（LLM）**的混合体。
4. **评估（Evals）就是 AI 时代的单元测试 + 回归测试**：没有 Golden Dataset 和自动评测，每次改 Prompt 都是在“拆东墙补西墙”。

---

## 二、7 阶段 24 周详细规划

### Stage 00（第 1–2 周）：范式转换与无框架最小 Agent
**模块**：`modules/stage00-raw-agent` | **零 AI 框架**（仅 JDK 21 `HttpClient` + Jackson + JUnit 5）

- **第 1 周：LLM 协议与上下文直觉**
  - 理解 LLM 是**无状态 HTTP 服务**，多轮对话本质是客户端每次把完整 `messages[]` 发回去。
  - 理解 Token 计费、Context Window、Temperature、`system / user / assistant / tool` 角色边界。
  - **实战 00-1**：纯 Java 21 `HttpClient` 调用 OpenAI 兼容接口（DeepSeek / Qwen / Ollama），实现普通调用 + **SSE 流式逐字输出**。
  - **实战 00-2**：实现 **Structured Output（JSON Schema 约束）**，把非结构化日志文本稳定解析为 Java `record`，并在 JSON 畸形时自动带错误信息重试一次。
- **第 2 周：手写 ReAct + Function Calling Agent Loop**
  - 彻底搞懂大模型如何“调用工具”：LLM **不会**自己执行代码，它只是输出结构化 `tool_calls` 请求，由你的 Java Dispatcher 执行后把结果以 `role=tool` 塞回对话继续推理。
  - **实战 00-3**：手写 `AgentLoop` 状态机，注册至少 2 个本地 Java 工具（如：解析模拟报错日志、查询模拟服务配置/指标），完成 ≥ 2 轮自主推理与工具调用。
  - **工程护栏**：强制加入 `maxSteps` 防死循环、单次调用超时、工具异常转 Observation（不崩主循环）及完整 JUnit 5 单元测试。
- **通关门槛（Exit Gate）**：不借助任何 AI 框架跑通多轮工具调用 Agent，并能向 AI 评审官讲清 `messages[]` 增长成本与工具调用失败恢复策略。

---

### Stage 01（第 3–5 周）：Spring AI 核心工程与上下文工程基础
**模块**：`modules/stage01-spring-ai-core`

- **第 3 周：Spring AI 编程模型与多模型路由**
  - 掌握 `ChatClient` Fluent API、`PromptTemplate`、System/User Prompt 工程化管理（外置模板文件，不硬编码长字符串）。
  - 实现基于 OpenAI 兼容协议的**多模型路由**（配置文件一键在 DeepSeek / Qwen / OpenAI / Ollama 间切换，区分“轻量路由模型”与“深度推理模型”）。
- **第 4 周：Advisors（拦截器链）与 Tool Calling 工程化**
  - 深入理解 Spring AI `CallAdvisor` / `StreamAdvisor`（类比 Spring AOP / Gateway Filter）。
  - 手写自定义 Advisor：请求耗时监控、Token 用量统计、上下文超限保护（Context Budgeting）。
  - 使用 `@Tool` / `ToolCallback` 暴露领域服务方法，规范工具描述（Tool Description 是给 LLM 看的“接口文档”）。
- **第 5 周：流式 Web 接口与上下文窗口治理**
  - 用 Spring WebFlux / Spring MVC `SseEmitter` 暴露生产级流式对话接口。
  - 实践 `BeanOutputConverter` 结构化输出 + 单元测试（Mock `ChatModel` 做到离线可测）。
- **通关门槛**：完成一个多模型可切换、带自定义监控/护栏 Advisor 与 ≥ 3 个领域工具的 Spring Boot 3 AI 微服务。

---

### Stage 02（第 6–9 周）：企业级 RAG、记忆系统与 LangChain4j 对照
**模块**：`modules/stage02-rag-and-memory`（前期无需 Docker，采用嵌入式/内存向量库 + 本地索引，后期可无缝切 PGVector / Qdrant / Redis）

- **第 6 周：文档解析、分块策略与向量检索**
  - 理解为什么“固定 500 字切分 + 纯向量检索”在生产环境效果极差。
  - 实战 Markdown / Runbook / 架构文档的**结构感知分块（按标题/代码块）**与**元数据标注**（服务名、环境、版本、更新时间）。
- **第 7 周：混合检索（Hybrid Search）、重排与 Agentic RAG**
  - 实现 **BM25 关键词检索 + 向量语义检索 + RRF（倒数排名融合）**（特别针对微服务错误码、类名、traceId 等精确匹配场景）。
  - 实践 Query Rewrite（查询改写）、Rerank 重排、**强制引用溯源（Citation）**与“无依据时拒答（Grounding）”。
- **第 8 周：Agent 记忆系统（Memory）与上下文压缩**
  - 区分 4 类记忆：Working Memory（当前窗口）、Short-Term（会话历史）、Long-Term（用户/系统长期事实）、Episodic（历史排障案例）。
  - 实现滑动窗口 + 摘要压缩（Compaction），防止长对话引发 Context Rot（上下文退化）和 Token 爆炸。
- **第 9 周：横向对照 LangChain4j & 输出架构决策记录（ADR）**
  - 用 **LangChain4j** 的声明式 `AiServices`、`ContentRetriever`、`ChatMemoryStore` 实现同一份 RAG + Memory 切片。
  - 在 `notes/adr/` 写下你的第一份一线框架选型 ADR：对比 Spring AI 与 LangChain4j 的扩展性、生态、社区活跃度与适用边界。
- **通关门槛**：同一批微服务排障知识库上，验证混合检索在错误码/专有名词召回率上显著优于纯向量检索，并交付 LangChain4j 对比 ADR。

---

### Stage 03（第 10–13 周）：MCP 协议与 Java + Python 跨语言生态协同
**模块**：`modules/stage03-mcp-java-client` + `python-sidecar/mcp_ops_server`

- **第 10 周：彻底理解 MCP（Model Context Protocol）**
  - 理解 MCP 的核心价值：将“模型应用（Host/Client）”与“外部工具/数据源（Server）”彻底解耦（AI 世界的 USB-C / Dubbo-gRPC）。
  - 掌握 MCP 三大原语：**Tools（可执行动作）**、**Resources（只读数据上下文）**、**Prompts（标准化提示模板）**，以及 `stdio` 与 `Streamable HTTP / SSE` 两种传输层。
- **第 11 周：Python `uv` + FastMCP 打造运维工具 Sidecar**
  - 用现代 Python 工具链 `uv` 编写轻量级 MCP Server，暴露 ≥ 3 个微服务排障工具（例如：日志异常聚合、Java 堆栈去噪分析、YAML/配置 Diff 对比）。
  - 体会何时该用 Python（快速数据处理/AI 生态库）何时该用 Java（核心交易/高并发控制面）。
- **第 12 周：Java Spring AI MCP Client 集成**
  - 使用 Spring AI MCP Client 动态发现并调用 Python MCP Server 暴露的工具，打通 **Java 核心服务 ↔ Python AI Sidecar** 跨语言链路。
- **第 13 周：工具安全治理（Tool Governance）**
  - 给所有工具分级：`READ_ONLY` vs `MUTATING`（写/变更操作）。
  - 实现参数白名单校验、幂等键（Idempotency Key）、执行超时与结构化审计日志，拦截未授权的写操作。
- **通关门槛**：Java Agent 能通过 MCP 动态发现并调用 Python Sidecar 工具完成一次跨进程排障，且未授权写操作会被确定性拦截。

---

### Stage 04（第 14–17 周）：多 Agent 编排、状态机、HITL 与 LangGraph 对照
**模块**：`modules/stage04-multi-agent-graph` + `python-sidecar/langgraph_reference`

- **第 14 周：Agentic Workflow 经典设计模式**
  - 掌握 Anthropic 总结的 5 大核心编排模式：**Prompt Chaining、Routing、Parallelization、Orchestrator-Worker、Evaluator-Optimizer**。
  - 学会判断：什么时候用单 Agent + 好工具，什么时候才真的需要多 Agent（避免“为了多 Agent 而多 Agent”导致延迟和错误放大）。
- **第 15–16 周：Spring AI Alibaba Graph 状态机与 HITL（人工介入）**
  - 用有向状态图（State Graph）建模复杂任务：共享 State Schema、条件边（Conditional Edge）、并行分支汇聚与状态持久化（Checkpoint）。
  - **关键实战**：实现 **Human-in-the-Loop（HITL）** 中断/恢复机制——当诊断 Agent 提出“重启服务 / 调整线程池参数 / 生成修复 PR”时，工作流自动挂起等待人工审批，审批通过/拒绝后再从断点恢复执行。
- **第 17 周：Python LangGraph 双向对照**
  - 在 `python-sidecar/langgraph_reference` 用 LangGraph 实现等价的状态图 + Checkpointer + `interrupt()` 审批流，吃透行业事实标准的设计思想，确保面试与跨团队协作游刃有余。
- **通关门槛**：Java 与 Python 两侧均跑通带状态持久化和 HITL 审批中断恢复的多 Agent 图编排，并能清晰阐述两者的选型权衡。

---

### Stage 05（第 18–20 周）：生产级工程化——评估、可观测性、安全与成本治理
**模块**：`modules/stage05-evals-observability`（这是 10 年 Java 架构师最容易拉开差距的黄金阶段！）

- **第 18 周：Eval-Driven Development（评估驱动开发）**
  - 构建包含 ≥ 20 个真实场景的 Golden Eval 数据集（正常问答、多工具链路、边界拒答、对抗注入）。
  - 实现自动化评测框架：确定性指标（Tool 选择准确率、参数合法率、JSON 遵循率）+ **LLM-as-a-Judge**（相关性、忠实度 Groundedness、完整性）。
- **第 19 周：全链路可观测性（OpenTelemetry）**
  - 结合 Micrometer / OpenTelemetry 埋点 Agent 全链路 Span：`User Request → Graph Node → LLM Call (tokens/latency/cost) → MCP Tool Call`。
  - 做到任何一次 Agent 抽风或慢请求，都能像排查微服务链路一样精确定位到具体哪一轮 Prompt 或哪个工具。
- **第 20 周：高可用、成本控制与安全防线**
  - **成本与高可用**：大小模型分级路由（便宜模型做意图分诊，强模型做根因推理）、主备模型自动降级、语义缓存、单会话 Token 预算熔断。
  - **AI 安全**：防间接提示词注入（Indirect Prompt Injection，如恶意日志内容劫持指令）、PII 敏感信息脱敏、最小权限工具令牌。
- **通关门槛**：一键运行评测套件输出准确率/成本/延迟报告；通过模拟主模型超时和 Prompt 注入攻击的自动化测试。

---

### Stage 06（第 21–24 周）：Capstone 综合实战 — 微服务智能运维与研发协作多 Agent 平台
**目录**：`capstone/ops-agent-platform`（详细架构见 [`docs/architecture/CAPSTONE_BLUEPRINT.md`](./architecture/CAPSTONE_BLUEPRINT.md)）

- **第 21 周**：搭建多 Agent 平台控制面骨架（Triage 路由 Agent + 共享故障上下文 State + 统一 API/SSE 网关）。
- **第 22 周**：接入双核心子 Agent——**日志/链路诊断 Agent（Python MCP Sidecar）** + **Runbook & Postmortem RAG Agent（混合检索 + 引用溯源）**。
- **第 23 周**：接入 **变更建议与修复 Agent（强制 HITL 审批门禁）** + OpenTelemetry 链路追踪 + 模型降级与 Token 预算控制。
- **第 24 周**：运行 ≥ 25 例微服务典型故障（Redis 热点超时、线程池打满、慢 SQL 级联雪崩、配置误变更、OOM）自动化 Eval 评测（目标准确率 ≥ 85%），完善架构图、演示录屏/脚本与面试答辩文档。

---

## 三、每周时间分配建议（在职 1.5–2 小时/天）

| 时段 | 建议投入 | 重点事项 |
| :--- | :--- | :--- |
| **周一 ~ 周四（每天 1.5h）** | 原理 + 编码 | 先花 20 分钟向 AI 搞懂概念与 Java 映射，其余 70 分钟手写代码与单测 |
| **周五（1.5h）** | Code Review + 复盘 | 让 AI 执行 `/review`，对照生产标准重构代码，用 `/handoff` 更新 `progress.yaml` |
| **周六或周日（2–3h）** | 阶段集成 + 笔记沉淀 | 串联本周模块跑通端到端 Demo，在 `notes/learning-log.md` 写下本周最深的 3 个认知升级 |

> **防倦怠原则**：每周留出至少 1 天完全不看代码，保证 6 个月可持续推进。
