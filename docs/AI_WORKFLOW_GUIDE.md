# AI 协作工作流指南（如何用任意 AI 驱动本仓库学习）

本仓库被设计为 **AI-Native 学习工程**：无论你今天在 **Antigravity (Orca)**、**Cursor**、**Claude Code**、**Codex**、还是 **IntelliJ IDEA + GitHub Copilot** 里打开它，AI 都会读取 [`AGENTS.md`](../AGENTS.md) 与 [`progress.yaml`](../progress.yaml)，瞬间进入一致的协作上下文。

---

## 一、日常学习的 4 步标准闭环（每天 1.5–2 小时）

### 第 1 步：开场同步（1 分钟）
在新会话里直接输入：
> **`/next`**（或：“请读取 AGENTS.md 和 progress.yaml，给我安排今天 90 分钟的实战任务”）

AI 会自动：
1. 读取 `progress.yaml` 确认你的当前阶段与上次断点；
2. 对照 `roadmap/curriculum.yaml` 提取下一个未完成任务；
3. 用你的 Java 分布式经验讲清核心原理，并给出今天的目标与边界（默认**导师模式**，不直接剧透完整答案）。

### 第 2 步：自己动手写代码（60 分钟）
- 卡住时，输入 **`/hint`** 获取分级提示（概念提示 → 接口设计提示 → 局部伪代码），保留深度思考。
- 遇到纯脚手架/样板代码（如 Maven 依赖、DTO、日志配置）不想浪费时间时，可以输入 **`/build`** 临时切换结对构建模式让 AI 直接生成，完成后输入 **`/tutor`** 切回导师模式。

### 第 3 步：架构级 Code Review（15 分钟）
写完核心代码和单元测试后，输入：
> **`/review`**（或：“请按生产级 Java + AI Agent 工程标准 Review 我刚写的代码”）

AI 会重点检查：
- 超时、重试、最大步数保护（`maxSteps`）、异常处理；
- 上下文是否膨胀、工具描述是否清晰、有无泄露 API Key 风险；
- 单测是否覆盖边界条件。

### 第 4 步：复盘与自动状态交接（5 分钟）
学习结束前输入：
> **`/handoff`**（或：“今天先到这里，帮我复盘并更新 progress.yaml 和学习日志”）

AI 会自动：
1. 更新 `progress.yaml` 的任务状态、完成度、`last_summary` 和 `next_recommended_action`；
2. 在 `notes/learning-log.md` 追加一条带日期的复盘记录；
3. 提醒你可以执行一次 `git commit` 留存当天里程碑。

---

## 二、常用协作指令速查

| 指令 | 作用 |
| :--- | :--- |
| `/status` | 汇总当前进度、已完成项、卡点与下一关出口条件 |
| `/next` | 规划今天 60–90 分钟的具体学习与动手任务 |
| `/hint` | 在不剧透完整代码的前提下获取分级提示 |
| `/review` | 按资深 Java + AI Agent 生产标准做代码与架构评审 |
| `/tutor` | 切换到严格架构师导师模式（默认，适合练习阶段） |
| `/build` | 切换到全速结对工程模式（适合脚手架、基础设施与 Capstone 项目） |
| `/eval` | 对当前阶段发起通关验收（运行编译/单测 + 2~3 道生产级架构追问） |
| `/handoff` | 结束本次会话：自动同步 `progress.yaml` 并追加 `notes/learning-log.md` |

---

## 三、跨平台切换 AI 工具的小技巧

- **支持自动加载规则的 IDE/CLI**（Antigravity / Cursor / Claude Code / GitHub Copilot）：打开仓库即可自动读取 `AGENTS.md` 或对应入口文件。
- **网页版大模型（如 ChatGPT / Gemini / Claude 网页端）**：把根目录的 `AGENTS.md` 和 `progress.yaml` 直接上传/粘贴进对话框，说一句“严格按这两个文件继续我的学习”，即可零成本迁移上下文。
- **如何查看或手工微调 `progress.yaml`**：直接用 IntelliJ IDEA 打开编辑即可，不需要任何专用工具。
