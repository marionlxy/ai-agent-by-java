# Capstone — `ops-agent-platform`（微服务智能运维与研发协作多 Agent 平台）

> **周期**：第 21–24 周（Stage 06）
> **完整架构蓝图**：见 [`docs/architecture/CAPSTONE_BLUEPRINT.md`](../../docs/architecture/CAPSTONE_BLUEPRINT.md)

## 模块整合路线
进入 Stage 06 后，将本目录取消根目录 `pom.xml` 中的模块注释，把前 5 个阶段打磨的核心能力汇聚为一个生产级代表作：
1. **Stage 01 控制面**：Spring Boot 3 + Spring AI 多模型路由网关、SSE 流式接口、Advisors 护栏；
2. **Stage 02 知识层**：Runbook & 历史故障复盘混合检索 RAG（BM25 + Vector + Rerank + 引用溯源）；
3. **Stage 03 工具层**：Spring AI MCP Client 对接 `python-sidecar/mcp_ops_server`；
4. **Stage 04 编排层**：Spring AI Alibaba Graph 多 Agent 状态机 + 强制 HITL 审批门禁；
5. **Stage 05 治理层**：OpenTelemetry 链路与成本追踪 + ≥ 25 例微服务故障 Golden Eval 自动化回归套件。
