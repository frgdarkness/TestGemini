# ⚡ Kiro Task Execution Workflow

> **🎯 Cross-IDE task execution from Kiro specifications**  
> Optimized task routing and execution across the IDE ecosystem

---

## 🌟 Workflow Overview

**Purpose**: Execute Kiro-created tasks using the most suitable IDE for each task type  
**Philosophy**: Right task, right tool, optimal execution  
**Integration**: Seamless handoff from Kiro specs to specialized IDE execution

---

## 🔍 Task Analysis & Routing

### Pre-Execution Analysis

**Context Loading Requirements**:
- Read `.kiro/specs/{feature_name}/requirements.md`
- Read `.kiro/specs/{feature_name}/design.md`
- Read `.kiro/specs/{feature_name}/tasks.md`
- Understand task context and dependencies
- Identify task type and complexity

**Task Classification**:
- **Simple Implementation**: Basic CRUD, UI components, simple logic
- **Complex Integration**: Multi-system integration, advanced algorithms
- **Platform-Specific**: iOS/Android native features, platform APIs
- **Infrastructure**: Database, deployment, configuration
- **Analysis & Optimization**: Code review, performance tuning

### IDE Routing Matrix

| Task Type | Primary IDE | Secondary IDE | Reasoning |
|-----------|-------------|---------------|----------|
| **Android Native** | Kiro | Trae | Kiro's Android expertise, Trae for complex integration |
| **iOS Native** | Trae | Cursor | Trae's iOS strength, Cursor for rapid prototyping |
| **React/Frontend** | Cursor | Trae | Cursor's frontend speed, Trae for complex state |
| **Backend APIs** | Trae | Claude | Trae's backend expertise, Claude for optimization |
| **Database Design** | Trae | Kiro | Trae's database skills, Kiro for mobile integration |
| **Code Analysis** | Claude | Trae | Claude's analysis strength, Trae for implementation |
| **Quick Fixes** | Qoder | Cursor | Qoder's speed, Cursor for UI fixes |
| **Complex Logic** | Trae | Claude | Trae's problem-solving, Claude for optimization |
| **Testing** | Trae | Kiro | Trae's testing expertise, Kiro for mobile testing |
| **Documentation** | Claude | Trae | Claude's writing skills, Trae for technical docs |

---

## 📋 Task List Management Protocol

### Mandatory Task List Creation

**🔴 CRITICAL REQUIREMENT**: Before executing any Kiro tasks, AI must create a comprehensive task list using the `todo_write` tool.

**Task List Generation Process**:
1. **Parse Kiro Specifications**: Read all `.kiro/specs/{feature_name}/tasks.md` files
2. **Extract All Tasks**: Identify every task, sub-task, and dependency
3. **Create Detailed Breakdown**: Convert high-level tasks into granular, actionable items
4. **Validate Completeness**: Ensure no task is missed (e.g., if Kiro has 20 tasks, todo list must have 20+ detailed tasks)
5. **Set Dependencies**: Establish correct execution order and task relationships
6. **Use todo_write Tool**: Create the complete task list before any execution begins

**Task List Requirements**:
- **Granular Detail**: Each task must be specific and actionable
- **Complete Coverage**: All Kiro tasks must be represented
- **Proper Prioritization**: High/medium/low priority assignment
- **Clear Status**: All tasks start as 'pending'
- **Dependency Mapping**: Tasks with dependencies clearly identified

**Quality Validation**:
- Cross-reference with original Kiro specifications
- Verify no tasks are duplicated or missing
- Confirm task breakdown is logical and executable
- Ensure task descriptions are clear and unambiguous

**Example Task Breakdown**:
```
Kiro Task: "Implement user authentication"
Detailed Todo Tasks:
1. Create user registration API endpoint
2. Implement login functionality
3. Add password hashing and validation
4. Create JWT token management
5. Implement logout functionality
6. Add authentication middleware
7. Create user profile management
8. Implement password reset feature
9. Add email verification
10. Write authentication tests
```

---

## 🎯 Execution Protocol

### Phase 1: Task Preparation

**🔴 MANDATORY: Complete Task List Generation**:
- **BEFORE ANY EXECUTION**: AI must create comprehensive task list using todo_write tool
- Generate ALL sub-tasks from Kiro specifications (e.g., if Kiro has 20 tasks, create all 20 detailed tasks)
- Break down complex tasks into granular, actionable items
- Ensure no task is missed or overlooked
- Validate task dependencies and execution order
- **BLOCKING RULE**: Cannot proceed to execution without complete task list

**Context Validation**:
- Verify all spec files exist and are complete
- Confirm task is ready for execution (not blocked by dependencies)
- Load relevant project context and constraints
- Identify required resources and tools

**IDE Selection Process**:
1. Analyze task type and complexity
2. Check IDE availability and current workload
3. Consider user preferences and project history
4. Select optimal IDE based on routing matrix
5. Prepare context handoff package

### Phase 2: Task Execution

**Pre-Execution Steps**:
- **VERIFY**: Complete task list has been created using todo_write tool
- **VALIDATE**: All Kiro tasks are represented in the todo list
- **CONFIRM**: Task dependencies and execution order are correct
- Update task status to 'in_progress' in Kiro specs
- Load full context in selected IDE
- Verify understanding of requirements and design
- Confirm implementation approach

**Execution Standards**:
- Implement only current task functionality
- Follow design specifications exactly
- Maintain code quality standards
- Include appropriate testing
- Document any deviations or issues

**Quality Checkpoints**:
- Verify against task requirements
- Test implementation thoroughly
- Check integration with existing code
- Validate against design specifications

### Phase 3: Task Completion

**Completion Verification**:
- All task objectives met
- Code passes quality standards
- Tests are passing
- Documentation is updated
- No breaking changes introduced

**Status Updates**:
- Update task status to 'completed' in Kiro specs
- Update parent task if all sub-tasks complete
- Log completion details and any notes
- Prepare handoff for next task if applicable

---

## 🔄 Cross-IDE Coordination

### Context Handoff Protocol

**Information Package**:
- Task specification and requirements
- Design context and constraints
- Implementation guidelines
- Quality standards and testing requirements
- Integration points and dependencies

**Handoff Validation**:
- Receiving IDE confirms context understanding
- Clarify any ambiguities before execution
- Establish communication channel for questions
- Set expectations for completion timeline

### Consistency Maintenance

**Code Standards**:
- Maintain consistent coding style across IDEs
- Follow project-specific conventions
- Use shared libraries and utilities
- Ensure compatible dependencies

**Quality Assurance**:
- Apply same quality standards regardless of IDE
- Use consistent testing approaches
- Maintain documentation standards
- Follow security best practices

---

## 🎛️ Advanced Routing Strategies

### Dynamic Load Balancing

**Workload Distribution**:
- Monitor IDE availability and current tasks
- Balance workload across available IDEs
- Consider task urgency and complexity
- Optimize for overall project velocity

**Performance Optimization**:
- Track execution times by IDE and task type
- Learn from historical performance data
- Adjust routing based on success rates
- Optimize for quality and speed

### Specialized Routing Rules

**Emergency Fixes**:
- Route critical bugs to fastest available IDE
- Prioritize experience with similar issues
- Ensure rapid response and resolution

**Complex Features**:
- Route to IDE with strongest relevant expertise
- Consider multi-IDE collaboration for large features
- Plan handoffs for different implementation phases

**Learning Opportunities**:
- Route tasks to IDEs for skill development
- Balance efficiency with capability building
- Document learning outcomes and improvements

---

## 📊 Monitoring & Optimization

### Performance Metrics

**Execution Metrics**:
- Task completion time by IDE
- Quality scores and defect rates
- User satisfaction ratings
- Rework and revision frequency

**Routing Effectiveness**:
- Accuracy of IDE selection
- Context handoff success rate
- Cross-IDE coordination efficiency
- Overall project velocity impact

### Continuous Improvement

**Learning Loop**:
- Analyze execution patterns and outcomes
- Identify optimization opportunities
- Update routing rules based on data
- Refine IDE capabilities and strengths

**Feedback Integration**:
- Collect user feedback on task execution
- Monitor IDE performance and capabilities
- Adjust strategies based on project needs
- Share learnings across the ecosystem

---

## 🚀 Best Practices

### For Task Execution
- **🔴 MANDATORY**: Create complete task list using todo_write tool before any execution
- **VALIDATE**: Ensure all Kiro tasks are represented in todo list
- Always load complete context before starting
- Verify understanding of requirements and design
- Implement incrementally with frequent validation
- Test thoroughly before marking complete
- Document any issues or deviations
- Update task status in todo list as work progresses

### For IDE Coordination
- Maintain clear communication channels
- Use consistent status update protocols
- Share context effectively across handoffs
- Coordinate on shared resources and dependencies

### For Quality Assurance
- Apply consistent standards across all IDEs
- Use automated testing where possible
- Maintain traceability to requirements
- Regular quality reviews and improvements

---

## 🎯 Success Indicators

**Execution Efficiency**: Optimal IDE utilization for each task type  
**Quality Consistency**: Uniform standards across all implementations  
**Delivery Speed**: Reduced execution time through optimal routing  
**Team Satisfaction**: Positive experience across all IDEs  
**Project Success**: Improved delivery outcomes and quality metrics

---

*This workflow ensures that Kiro's excellent task creation is complemented by optimal execution across the entire IDE ecosystem.*