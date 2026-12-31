# Capstone 综合项目架构蓝图：`ops-agent-platform`

> **项目名称**：分布式微服务智能运维与研发协作多 Agent 平台（`ops-agent-platform`）
> **定位**：Stage 06（第 21–24 周）收官作品集项目，将 **10 年 Java 微服务/分布式架构经验** 与 **现代多 Agent 工程能力** 深度融合，打造可直接用于资深岗位面试答辩与开源展示的代表作。

---

## 一、核心业务场景与价值

在典型的 Spring Cloud 微服务生产环境中，线上突发告警（如接口 P99 飙升、Redis 超时、线程池打满、慢 SQL 拖垮下游、发布后异常激增）时，值班工程师通常需要手忙脚乱地在日志平台、链路追踪、指标监控、历史故障复盘和 Runbook 文档间来回切换。

`ops-agent-platform` 通过**确定性工作流控制面 + 专业化多 Agent 协同 + 强制人工审批护栏**，实现从告警接入到根因报告与安全修复建议的端到端自动化辅助：
1. **秒级故障分诊**：识别告警类型、受影响服务拓扑与优先级。
2. **多源并行取证**：并行拉取日志异常聚类、堆栈去噪分析、指标/配置变更 Diff（通过 Python MCP Sidecar）以及历史故障复盘/Runbook 知识库（混合 RAG + 精确引用）。
3. **带证据链的根因假设**：生成结构化根因分析报告，每条结论必须附带日志片段或 Runbook 出处，无证据时明确声明不确定性。
4. **安全可控的修复动作（Mandatory HITL）**：生成回滚命令 / 限流配置调整 / 修复 Issue 或 PR 草案，**所有写操作强制在 HITL 审批门禁挂起**，必须经人类值班工程师批准后才能执行。

---

## 二、系统总体架构图

```mermaid
flowchart TD
    User["值班工程师 / 告警 Webhook"] --> Gateway["Java Spring Boot 3 API & SSE Gateway\n(鉴权 / 限流 / Token 预算 / 审计)"]
    Gateway --> Orchestrator["Triage & Orchestrator Graph\n(Spring AI Alibaba Graph + Checkpoint)"]

    Orchestrator -->|路由与并行派发| LogAgent["Log & Trace Diagnosis Agent\n(Spring AI + MCP Client)"]
    Orchestrator -->|路由与并行派发| RagAgent["Runbook & Postmortem RAG Agent\n(Hybrid BM25+Vector + Rerank)"]

    LogAgent -->|MCP stdio / HTTP| PyMCP["Python FastMCP Ops Sidecar\n(日志聚类 / 堆栈分析 / 配置 Diff / 指标检测)"]
    RagAgent --> KB["企业排障知识库\n(Runbooks / ADRs / 历史 Postmortems)"]

    LogAgent --> Synthesizer["Evidence Synthesizer & Reviewer\n(交叉校验证据链与幻觉检查)"]
    RagAgent --> Synthesizer

    Synthesizer --> RemAgent["Remediation Proposal Agent\n(生成修复/回滚方案)"]
    RemAgent --> HITL{"Mandatory HITL 审批门禁\n(Interrupt / Resume)"}

    HITL -->|拒绝 / 修改意见| RemAgent
    HITL -->|人工批准| ActionExec["受控执行器\n(幂等键 / 最小权限 / 审计日志)"]

    subgraph Governance["生产级横切治理层 (Stage 05 复用)"]
        Router["Multi-Model Router & Fallback\n(轻量路由模型 + 强推理模型)"]
        OTel["OpenTelemetry Tracing\n(LLM / Tool / Graph Spans & Cost)"]
        Evals["Automated Eval Harness\n(25+ 故障 Golden Set + LLM-as-Judge)"]
    end

    Orchestrator -.-> Router
    Orchestrator -.-> OTel
```

---

## 三、技术栈与分层职责

| 层级 | 技术选型 | 架构职责 |
| :--- | :--- | :--- |
| **控制面与核心服务** | Java 21 + Spring Boot 3.4 + Spring AI | API/SSE 网关、多模型路由、状态机编排、安全拦截、审计与权限控制 |
| **多 Agent 状态机** | Spring AI Alibaba Graph | 确定性节点编排、共享故障 State、Checkpoint 持久化、HITL 中断与恢复 |
| **跨语言工具生态** | Python 3.11 + `uv` + FastMCP | 日志聚合、Java 堆栈异常模式提取、YAML/配置对比等数据处理类工具 |
| **知识检索与记忆** | Hybrid RAG (BM25 + Vector + Rerank) | Runbook、架构 ADR、历史事故复盘检索（强引用溯源 + 拒答保护） |
| **可观测性与评估** | OpenTelemetry + Micrometer + Golden Eval Suite | 全链路 Trace/Token/成本追踪、25+ 微服务典型故障自动化回归评测 |

---

## 四、验收与作品集展示标准（Exit Criteria）

1. **端到端演示闭环**：准备 3 套逼真的模拟微服务故障数据集（如：`order-service` Redis 热点 Key 超时、`payment-service` 线程池耗尽级联阻塞、`inventory-service` 发布后配置误改），一键触发诊断 → 输出带证据引用的根因报告 → 停在 HITL 审批点 → 批准后产出修复脚本/工单。
2. **评测量化背书**：自动化评测套件覆盖 ≥ 25 个用例（含正常故障、信息不足需追问、恶意日志 Prompt 注入），分诊与根因命中率 ≥ 85%，危险工具越权拦截率 100%。
3. **面试答辩材料**：沉淀完整架构决策记录（ADR）、成本与延迟实测数据、失败案例复盘（Agent 如何从工具报错或幻觉中恢复）。
