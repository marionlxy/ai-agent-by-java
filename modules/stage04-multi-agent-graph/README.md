# Stage 04 — 多 Agent 编排、状态机、HITL 与 LangGraph 对照（第 14–17 周）

> **前置条件**：通过 `stage02`、`stage03`。本模块与 `python-sidecar/langgraph_reference` 联动。

## 核心目标
- 掌握 5 大经典 Agentic 编排模式（Chaining、Routing、Parallelization、Orchestrator-Worker、Evaluator-Optimizer），理解 Workflow 与 Autonomous Agent 的边界。
- 用 **Spring AI Alibaba Graph** 实现共享 State、条件边、并行分支、Checkpoint 状态持久化与 **Human-in-the-Loop（HITL）人工审批中断/恢复**。
- 在 `python-sidecar/langgraph_reference` 中用 **Python LangGraph** 复现等价状态图，吃透跨语言行业标准。
