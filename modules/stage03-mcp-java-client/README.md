# Stage 03 — MCP 协议与 Java + Python 跨语言工具协同（第 10–13 周）

> **前置条件**：通过 `stage01`、`stage02`。本模块与 `python-sidecar/mcp_ops_server` 联动。

## 核心目标
- 掌握 MCP（Model Context Protocol）的 Host / Client / Server 架构、`Tools / Resources / Prompts` 三大原语，以及 `stdio` 与 `Streamable HTTP / SSE` 传输方式。
- 使用 Spring AI MCP Client 动态发现并调用 Python FastMCP Sidecar 暴露的运维排障工具。
- 落实工具安全治理：读写分离（`READ_ONLY` vs `MUTATING`）、参数白名单校验、幂等键、超时与审计日志。
