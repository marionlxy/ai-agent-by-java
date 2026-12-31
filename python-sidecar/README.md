# Python Sidecar（Stage 03 MCP Server + Stage 04 LangGraph 对照）

本目录使用现代 Python 工具链 **`uv`** 管理依赖（本地已验证 Python `3.11.15` + `uv 0.12.6`），与 Java Spring AI 主干工程协同构成混合式 AI Agent 架构。

## 目录规划
- `mcp_ops_server/`（Stage 03）：基于 `FastMCP` 的运维排障工具服务端（日志异常聚类、Java 堆栈分析、YAML/配置 Diff），由 `modules/stage03-mcp-java-client` 通过 MCP 协议调用。
- `langgraph_reference/`（Stage 04）：基于 `LangGraph` 的有状态图编排 + Checkpointer + `interrupt()` HITL 对照原型，与 `modules/stage04-multi-agent-graph`（Spring AI Alibaba Graph）形成双向对照。

## 进入 Stage 03 时的初始化命令
```powershell
cd python-sidecar
uv sync --extra mcp --extra dev
```
