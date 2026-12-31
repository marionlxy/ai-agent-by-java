# Stage 00 — 范式转换与无框架最小 Agent（第 1–2 周）

> **铁律**：本模块**禁止引入任何 AI 框架**（仅用 JDK 21 `java.net.http.HttpClient` + Jackson + JUnit 5）。先亲手造一次轮子，彻底打破 LLM 与 Agent 的黑盒！

## 学习目标
1. 理解 LLM API 的**无状态 HTTP 本质**、Token 计费、Context Window 与 `system / user / assistant / tool` 消息协议。
2. 亲手实现 **SSE（Server-Sent Events）流式输出解析**。
3. 掌握 **Structured Output（JSON Schema 约束）**，把自然语言输出稳定反序列化为 Java `record`。
4. 手写完整的 **ReAct + Function Calling Agent Loop**（含 `maxSteps` 防死循环、超时保护、工具异常转 Observation）。

## 实战任务清单
- [ ] **Exercise 00-0**：复制根目录 `.env.example` 为 `.env` 填入 API Key，执行 `mvn -pl modules/stage00-raw-agent exec:java` 验证环境。
- [ ] **Exercise 00-1**：实现 `RawLlmClient`，用纯 Java 21 `HttpClient` 发送 `/chat/completions` 请求，分别支持同步调用与 SSE 流式逐字回调。
- [ ] **Exercise 00-2**：实现结构化故障摘要提取（把一段模拟 Java 异常日志解析为强类型 `IncidentSummary` record），并在 JSON 解析失败时自动附带错误信息重试 1 次。
- [ ] **Exercise 00-3**：手写 `ReActAgentLoop` 与 `ToolRegistry`，注册至少 2 个本地 Java 工具（如：`searchMockLogs`、`getServiceConfig`），让 Agent 自主进行 ≥ 2 轮推理和工具调用，并补齐 JUnit 5 单元测试。

## 通关门槛（Exit Gate）
完成全部练习后，向你的 AI 导师发送 `/eval`，通过代码评审 + 概念追问后即可解锁 Stage 01！
