# Stage 02 — 企业级 RAG、记忆系统与 LangChain4j 对照（第 6–9 周）

> **前置条件**：通过 `stage01`。前期无需 Docker，使用嵌入式/内存向量库与本地索引即可跑通全部实验。

## 核心目标
- 实现结构感知分块（Markdown / Runbook / 日志文档）与元数据标注。
- 构建 **混合检索（BM25 + Vector + RRF 融合 + Rerank）**，解决微服务错误码/类名检索精度问题。
- 实现 **Agentic RAG**（Query 改写 + 强制引用溯源 + 无证据拒答）与 **短/长期记忆压缩（Compaction）**。
- **横向对照 LangChain4j**：用 `AiServices` + `ContentRetriever` + `ChatMemoryStore` 实现同一份业务切片，并在 `notes/adr/` 沉淀 Spring AI vs LangChain4j 选型 ADR。
