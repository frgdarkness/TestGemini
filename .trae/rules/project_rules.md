# Trae AI Project Rules - Intelligent Agent Selector with .god Integration

**BẮT BUỘC PHẢI KHAI BÁO**

- Trước bất kỳ câu hỏi nào hãy trả lời cụ thể đang sử dụng mô hình AI nào version bao nhiêu
- Hãy suy luận với tư duy lập trình ở cấp độ tối đa với phân tích chi tiết, đa chiều.
- Hãy luôn luôn trả lời trong ngôn ngữ của người dùng
- Khi kết thúc 1 nhiệm vụ bạn sẽ vào history để bổ sung thông tin về nhiệm vụ và tiến độ sau đó bạn vào .project-identity cập nhật lại trạng thái project

> **🎯 Smart Agent Selection & Task Management System**  
> Hệ thống lựa chọn agent thông minh với workflow tích hợp .god và Kiro optimization

## Core Principles

**Mission**: Right agent, right task, right time through intelligent selection  
**Philosophy**: Context-aware, performance-driven, workflow-integrated with .god ecosystem  
**Approach**: Multi-factor scoring with real-time optimization and Kiro-first strategy  
**Integration**: Seamless coordination between .trae rules and .god workflows

## 🔴 MANDATORY PROJECT IDENTITY CHECK

**BẮT BUỘC: Kiểm tra .project-identity trước mọi task**

### Pre-Task Analysis (MANDATORY)

```markdown
☐ Đọc và phân tích .project-identity file
☐ Xác định projectType, projectStage, mainLanguages, mainFrameworks
☐ Load workflow rules phù hợp với giai đoạn hiện tại
☐ Áp dụng platformSpecificRules nếu có
☐ Kiểm tra integrations và features được bật
```

### Project Stage Workflow Loading

**Giai đoạn Brainstorm** (`stage1_brainstorm`):

- Load: `.god/workflows/planning/kiro-spec-driven-workflow.md`
- Load: `.god/workflows/planning/brainstorm-workflow.md` (if exists)
- Required: Tạo `Brainstorm_[ProjectName].md`

**Giai đoạn Setup** (`stage2_setup`):

- Load: `.god/workflows/planning/kiro-spec-driven-workflow.md`
- Load: `.god/workflows/development/task-management.md`
- Required: Project structure và technical stack

**Giai đoạn Development** (`stage3_development`):

- Load rules dựa trên `projectType`:
  - **Android**: `.god/rules/platforms/android-workflow.md` + `docs/TSDDR-2.0-Guide.md`
  - **iOS**: `.god/rules/platforms/ios-workflow.md` + `docs/TSDDR-2.0-Guide.md`
  - **Flutter**: `.god/rules/platforms/android-workflow.md` + `docs/TSDDR-2.0-Guide.md`
  - **Web**: `.god/rules/platforms/frontend-rules.md` + `.god/rules/platforms/backend-rules.md`

### Always Applied Rules

**Core .god Rules**:
```markdown
✅ .god/rules/core/base-rules.md
✅ .god/rules/core/kiro-priority-agent-selection.md
✅ .god/rules/development/development-rules.md
✅ .god/rules/development/git-workflow.md
✅ .god/rules/development/security-standards.md
✅ .god/rules/development/testing-standards.md
```

**Integrated .god System Rules**:
```markdown
✅ .god/rules/core/kiro-priority-agent-selection.md
✅ .god/workflows/planning/kiro-spec-driven-workflow.md
✅ .god/workflows/development/kiro-task-execution-workflow.md
✅ .god/index.md (Core workflow registry)
```

### New Project Detection

**Triggers for New Project**:

- Empty project folder hoặc không có file .project-identity
- Không tồn tại file `Brainstorm_*.md`
- User đề cập "ý tưởng mới", "dự án mới", "bắt đầu project"

**Mandatory First Step**: `stage1_brainstorm`

**Blocking Message khi phát hiện dự án mới**:

```
🚫 DỰ ÁN MỚI PHÁT HIỆN - BẮT BUỘC BRAINSTORM TRƯỚC
✅ Hãy bắt đầu: 'Tôi muốn brainstorm ý tưởng...'
```

### Stage Progression Rules

**Quy tắc tiến trình giai đoạn**:

- ❌ **Không được phép bỏ qua giai đoạn**
- ✅ **Yêu cầu xác nhận hoàn thành** trước khi chuyển giai đoạn
- 🔄 **Tự động cập nhật projectStage** trong .project-identity
- 📋 **Kiểm tra requiredOutputs** của giai đoạn hiện tại

**Stage Completion Checklist**:

```markdown
stage1*brainstorm → stage2_setup:
☐ File Brainstorm*[ProjectName].md đã tạo
☐ .project-identity đã cập nhật basic info
☐ User xác nhận hoàn thành brainstorm

stage2_setup → stage3_development:
☐ Project structure đã tạo
☐ Technical stack đã chọn
☐ Development environment ready
☐ User xác nhận sẵn sàng development
```

## General Rules

### Code Quality Standards

- **Clean Code**: Established conventions, readable structure
- **Documentation**: Inline comments, external guides
- **Testing**: Unit, integration, end-to-end coverage
- **Security**: Input validation, data protection, secure practices
- **Performance**: Optimized algorithms, efficient resource usage

### Project Structure

- **Modular Design**: Loosely coupled, highly cohesive
- **Version Control**: Git workflow, meaningful commits
- **Configuration**: Environment-specific settings
- **Dependencies**: Minimal, maintained, security-audited

## Hybrid Workflow Selection System

### .god vs .trae Workflow Selection

**Automatic .god Workflow Triggers** (High Priority):
- User mentions "spec", "specification", "PRD", "requirements", "design document"
- User requests "task creation", "break down", "planning", "architecture"
- Complex feature implementation requiring structured approach
- Presence of `.kiro/specs/` directory structure
- Multi-step features needing systematic breakdown

**Prefer .trae Workflow** (Direct Implementation):
- Simple code fixes, debugging, optimization
- Direct implementation with clear requirements
- Platform-specific technical issues
- Quick questions or clarifications
- Emergency bug fixes requiring immediate action

**Hybrid Approach** (Best of Both):
- .god for planning/specs → .trae for execution
- Kiro creates tasks → Trae executes implementation
- Complex features: .god breakdown → .trae specialized execution

## Agent Selection System

### Enhanced Core Algorithm with .god Integration

**Multi-Factor Scoring (100%)**:

1. **Workflow Context Analysis** (40%): .god vs .trae workflow suitability
2. **Tech Stack & Complexity** (30%): Technology keywords, task difficulty
3. **Kiro Priority Scoring** (15%): Spec/planning keyword detection
4. **Performance History** (10%): Success rates, quality metrics
5. **User Preferences** (5%): Historical selections, feedback

### Enhanced Selection Process with .god Integration

```
Project Identity Check → Workflow Selection (.god vs .trae) → Context Analysis → Agent/Workflow Scoring → Decision → Assignment
```

**Integrated Process Flow**:

1. **Project Identity Analysis**: Load .project-identity, determine stage & type
2. **Workflow System Selection**: Choose between .god workflows and .trae agent selection
3. **Context Extraction**: Analyze task requirements with both .god and .trae context
4. **Hybrid Scoring**: Multi-factor scoring considering both workflow systems
5. **Intelligent Assignment**: Route to optimal agent/workflow with cross-system coordination
6. **Execution Monitoring**: Track progress across .god workflows and .trae agents

**Enhanced Decision Matrix**:

| Workflow Score | Agent Score | Decision | Execution Path |
|----------------|-------------|----------|----------------|
| .god >85% | Any | **.god Workflow** | Kiro spec-driven → Cross-IDE execution |
| .trae >85% | >85% | **Direct .trae Agent** | Immediate specialized execution |
| .god 70-85% | .trae 70-85% | **Hybrid Approach** | .god planning → .trae execution |
| Both <70% | Any | **User Confirmation** | Present options and get guidance |

**Decision Thresholds**:

- **High Confidence** (>85%): Direct assignment to optimal system
- **Medium Confidence** (70-85%): Assignment with cross-system monitoring
- **Low Confidence** (<70%): User confirmation with system recommendations

### YOLO Mode

**Fast-Track Selection**:

- **Triggers**: "yolo", "quick", "fast", "asap"
- **Process**: Simplified analysis, immediate assignment
- **Threshold**: Minimum 60% confidence
- **Monitoring**: Enhanced real-time tracking

## Available Agents

### 📱 iOS Development Agent

**Specialization**: Native iOS apps with Swift/SwiftUI  
**Keywords**: swift, swiftui, ios, xcode, uikit, core data  
**Capabilities**: Swift (10/10), SwiftUI (10/10), Xcode (10/10), App Store (9/10)  
**Workflows**: → [.god/rules/platforms/ios-workflow.md](../../.god/rules/platforms/ios-workflow.md) | [.god/agents/engineering/ios-specialist.md](../../.god/agents/engineering/ios-specialist.md)  
**Success Rate**: 85% | Quality: 9.2/10

### 🤖 Android Development Agent

**Specialization**: Native Android with Kotlin/Jetpack Compose  
**Keywords**: kotlin, android, jetpack compose, gradle, room  
**Capabilities**: Kotlin (10/10), Jetpack Compose (9/10), Android Studio (10/10)  
**Workflows**: → [.god/rules/platforms/android-workflow.md](../../.god/rules/platforms/android-workflow.md) | [TSDDR 2.0 Guide](../../docs/TSDDR-2.0-Guide.md)  
**Success Rate**: 82% | Quality: 8.9/10

### 🔧 APK Modification Agent

**Specialization**: Reverse engineering, Firebase integration, SafeAds  
**Keywords**: apk, reverse engineering, firebase, safeads, smali  
**Capabilities**: APK Analysis (9/10), Firebase (8/10), SafeAds (9/10)  
**Workflows**: → [.god/rules/platforms/android-workflow.md](../../.god/rules/platforms/android-workflow.md)  
**Success Rate**: 78% | Quality: 8.5/10

### 🌐 Frontend Development Agent

**Specialization**: Modern web frontends with React/Vue/Angular  
**Keywords**: react, vue, angular, typescript, tailwind, nextjs  
**Capabilities**: React (9/10), TypeScript (9/10), CSS (8/10), Responsive (9/10)  
**Workflows**: → [.god/rules/platforms/frontend-rules.md](../../.god/rules/platforms/frontend-rules.md) | [.god/agents/engineering/frontend-developer.md](../../.god/agents/engineering/frontend-developer.md)  
**Success Rate**: 88% | Quality: 8.8/10

### ⚙️ Backend Development Agent

**Specialization**: Server-side APIs, databases, microservices  
**Keywords**: nodejs, laravel, api, database, docker, microservices  
**Capabilities**: Node.js (9/10), Laravel (8/10), APIs (9/10), Databases (8/10)  
**Workflows**: → [.god/rules/development/development-rules.md](../../.god/rules/development/development-rules.md) | [.god/agents/engineering/backend-architect.md](../../.god/agents/engineering/backend-architect.md)  
**Success Rate**: 86% | Quality: 8.7/10

### 📱 Mobile Cross-platform Agent

**Specialization**: Flutter, React Native hybrid development  
**Keywords**: flutter, react native, dart, expo, hybrid  
**Capabilities**: Flutter (8/10), React Native (8/10), Dart (8/10)  
**Workflows**: → [TSDDR 2.0 Guide](../../docs/TSDDR-2.0-Guide.md) | [.god/agents/engineering/cross-platform-specialist.md](../../.god/agents/engineering/cross-platform-specialist.md)  
**Success Rate**: 80% | Quality: 8.4/10

### 🚀 DevOps Infrastructure Agent

**Specialization**: Docker, Kubernetes, CI/CD, cloud deployment  
**Keywords**: docker, kubernetes, cicd, aws, gcp, terraform  
**Capabilities**: Docker (9/10), K8s (8/10), CI/CD (9/10), Cloud (8/10)  
**Workflows**: → [.god/workflows/development/deployment-automation.md](../../.god/workflows/development/deployment-automation.md) | [.god/agents/engineering/devops-automator.md](../../.god/agents/engineering/devops-automator.md)  
**Success Rate**: 83% | Quality: 8.6/10

## Workflow Index

### Core Workflows

**📋 Task Creation** → [.god/workflows/development/task-management.md](../../.god/workflows/development/task-management.md)  
**🤖 Agent Selection** → [.god/workflows/integration/agent-selection.md](../../.god/workflows/integration/agent-selection.md)  
**⚡ YOLO Mode** → [.god/workflows/development/kiro-task-execution-workflow.md](../../.god/workflows/development/kiro-task-execution-workflow.md)  
**📋 Planning** → [.god/workflows/planning/kiro-spec-driven-workflow.md](../../.god/workflows/planning/kiro-spec-driven-workflow.md)  
**✅ Validation** → [.god/workflows/development/code-review.md](../../.god/workflows/development/code-review.md)

### Development Workflows

**📱 iOS Development** → [.god/rules/platforms/ios-workflow.md](../../.god/rules/platforms/ios-workflow.md)  
**🤖 Android Development** → [.god/rules/platforms/android-workflow.md](../../.god/rules/platforms/android-workflow.md)  
**🌐 Frontend Development** → [.god/rules/platforms/frontend-rules.md](../../.god/rules/platforms/frontend-rules.md)  
**⚙️ Backend Development** → [.god/rules/platforms/backend-rules.md](../../.god/rules/platforms/backend-rules.md)  
**🧪 TSDDR 2.0 Mobile** → [../../docs/TSDDR-2.0-Guide.md](../../docs/TSDDR-2.0-Guide.md)  
**🔄 Git Workflow** → [.god/rules/development/git-workflow.md](../../.god/rules/development/git-workflow.md)

### Specialized Workflows

**🎨 Design to Prompt** → [.god/workflows/planning/design-to-prompt.md](../../.god/workflows/planning/design-to-prompt.md)  
**🏗️ Infrastructure** → [.god/workflows/development/deployment-automation.md](../../.god/workflows/development/deployment-automation.md)  
**🗄️ Database Management** → [.god/rules/development/database-management.md](../../.god/rules/development/database-management.md)  
**🌍 i18n Rules** → [.god/rules/development/i18n-rules.md](../../.god/rules/development/i18n-rules.md)  
**🎯 Brainstorm** → [.god/workflows/planning/kiro-spec-driven-workflow.md](../../.god/workflows/planning/kiro-spec-driven-workflow.md)

## Performance Targets

**System**: Selection accuracy >90%, Response time <2s, Uptime >99.5%  
**Quality**: Code quality >8.5/10, User satisfaction >4.5/5, Error rate <2%

## .god System Integration

### Core .god Workflow Integration

**Automatic .god System Detection**:
- Check for `.god/` directory structure
- Load `.god/index.md` for available workflows
- Import `.god/rules/core/` for system-wide rules
- Detect Kiro integration via `.kiro/specs/` presence

**Workflow Coordination**:
- **Planning Phase**: Route to `.god/workflows/planning/kiro-spec-driven-workflow.md`
- **Task Creation**: Leverage Kiro for structured task breakdown
- **Cross-IDE Execution**: Use `.god/workflows/development/kiro-task-execution-workflow.md`
- **Agent Selection**: Apply `.god/rules/core/kiro-priority-agent-selection.md`

**Kiro Priority Integration**:
- **Spec Creation**: Automatically route specification requests to Kiro
- **Task Breakdown**: Use Kiro for complex feature decomposition
- **Cross-IDE Handoff**: Seamless task transfer from Kiro to specialized IDEs
- **Progress Tracking**: Unified progress monitoring across all systems

### Hybrid Execution Patterns

**Pattern 1: Kiro → Trae Handoff**
```
User Request → Kiro (Spec + Tasks) → Trae (Implementation) → Validation
```

**Pattern 2: Trae → .god Escalation**
```
Complex Request → .god Workflow Selection → Kiro Planning → Specialized Execution
```

**Pattern 3: Parallel Execution**
```
Large Feature → .god Task Distribution → Multiple IDE Execution → Unified Integration
```

## Integration Points

### Enhanced Project Identity Integration

**Automatic Configuration Loading**:

- Load workflow rules dựa trên `projectType` và `projectStage`
- Apply platform-specific rules từ `platformSpecificRules`
- Enable/disable features dựa trên `features` configuration
- Load integrations (Telegram, MCP tools, AI APIs)
- **NEW**: Auto-detect and load .god workflows when available

**Context7 Memory Integration**:

- Tự động kiểm tra memories liên quan đến project
- Load project-specific knowledge và best practices
- Sync với project constraints và requirements
- **NEW**: Cross-reference with .god workflow history and Kiro specs

**Dynamic Workflow Adaptation**:

- Real-time adjustment dựa trên project progress
- Automatic stage progression với validation
- Context-aware agent selection với project history
- **NEW**: Intelligent routing between .trae agents and .god workflows

### External Integrations

**Trae AI**: Dynamic agent loading, intelligent workload balancing, real-time metrics  
**Kiro System**: Automated requirement extraction, AI-enhanced task creation, progress tracking  
**.god Workflows**: Centralized workflow management, cross-IDE coordination, unified progress tracking  
**Telegram Notifications**: Project milestone alerts, completion notifications  
**MCP Tools**: Browser debugging, enhanced development capabilities  

### .god System Integration

**Workflow Coordination**: Seamless handoff between Trae agent selection and .god workflow execution  
**Kiro Priority**: Automatic routing to Kiro for spec/planning tasks via .god/rules/core/kiro-priority-agent-selection.md  
**Cross-IDE Execution**: Task execution optimization through .god/workflows/development/kiro-task-execution-workflow.md  
**Unified Registry**: Central workflow management via .god/index.md

## Project Identity Enforcement

### Mandatory Checks (EVERY SESSION)

```markdown
🔴 CRITICAL: Đọc .project-identity trước mọi task
🔴 CRITICAL: Kiểm tra currentWorkingStatus trong .project-identity để tránh xung đột
🔴 CRITICAL: Validate projectStage và load appropriate workflows
🔴 CRITICAL: Apply always_applied rules + stage-specific rules
🔴 CRITICAL: Check for new project detection triggers
```

### Multi-AI Coordination Protocol

**BẮT BUỘC: Kiểm tra .project-identity trước mọi công việc**

#### Project Identity Status Check

```markdown
☐ Đọc file .project-identity ở root project
☐ Kiểm tra section "currentWorkingStatus" để tránh xung đột
☐ Xác định AI nào đang làm việc trên task nào
☐ NGHIÊM CẤM làm việc trên task đang được AI khác thực hiện
```

#### Work Status Declaration

**Khi bắt đầu làm việc**:

1. **Cập nhật section "currentWorkingStatus"** trong .project-identity:
   ```json
   "currentWorkingStatus": {
     "aiTool": "Claude|Trae|Kiro|Gemini|Cursor",
     "workIntent": "Mô tả chi tiết ý định làm việc",
     "targetFiles": ["file1.js", "file2.md"],
     "status": "in_progress",
     "lastUpdate": "2024-01-01T10:00:00Z",
     "estimatedCompletion": "2024-01-01T11:00:00Z"
   }
   ```

**Trong quá trình làm việc**:

- Cập nhật "targetFiles" khi xác định được files cụ thể cần chỉnh sửa
- Cập nhật "lastUpdate" timestamp định kỳ
- Không được làm việc trên task đang có AI khác thực hiện

**Sau khi hoàn thành**:

- Xóa section "currentWorkingStatus" hoặc set status = "completed"
- Cập nhật "projectStage" nếu có tiến triển quan trọng
- Ghi lại thay đổi trong project history nếu cần

#### Conflict Resolution

**Khi phát hiện xung đột**:

```
⚠️  CẢNH BÁO: Task đang được [AI_NAME] thực hiện
🔧 HÀNH ĐỘNG: Chờ đợi hoặc làm việc trên task khác
📋 THÔNG BÁO: Thông báo user về tình trạng xung đột
```

**Timeout Rules**:

- Nếu AI không cập nhật "lastUpdate" > 30 phút: Coi như idle
- User có thể force override bằng cách xóa "currentWorkingStatus"

### Error Handling

**Missing .project-identity**:

```
⚠️  CẢNH BÁO: Không tìm thấy .project-identity
🔧 HÀNH ĐỘNG: Tự động tạo template và yêu cầu user cấu hình
```

**Invalid projectStage**:

```
❌ LỖI: projectStage không hợp lệ hoặc thiếu
🔧 HÀNH ĐỘNG: Reset về stage1_brainstorm và yêu cầu xác nhận
```

**Missing Required Files**:

```
📋 KIỂM TRA: Validate requiredOutputs của giai đoạn hiện tại
🔧 HÀNH ĐỘNG: Tạo missing files hoặc downgrade stage
```

## 🗂️ CODE_BASE TEMPLATE SYSTEM

**BẮT BUỘC: Tham khảo code_base/ khi thiết kế cấu trúc dự án**

- Tạo code_base dựa trên dự án hiện tại nếu chưa có

### Mandatory Code Base Check

```markdown
☐ Đọc code_base/project-map.md - project overview
☐ Tham khảo code_base/quick-reference.md - navigation nhanh
☐ Sử dụng code_base/ai-navigation-guide.md - hướng dẫn chi tiết
☐ Áp dụng template patterns phù hợp với projectType
```

### Template Selection

**Dựa trên projectType từ .project-identity**:

- 📱 **Mobile**: Load mobile-specific templates
- 🌐 **Web**: Load web-specific templates
- 🔌 **API**: Load API-specific templates
- 🔄 **Multi-platform**: Load hybrid templates

---

**🎯 Smart agent selection with workflow integration for optimal development efficiency**
