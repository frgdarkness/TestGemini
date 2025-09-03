# .god/ - Universal AI Rules & Configuration Hub

> **🎯 Central Command Center for Multi-IDE AI Development**  
> Unified rules, agents, and workflows for consistent AI behavior across all IDEs

## 📁 Structure Overview

```
.god/
├── index.md              # Main navigation hub (ENTRY POINT)
├── README.md             # This file
├── agents/               # Standardized AI agents
│   ├── index.md         # Agent registry
│   ├── engineering/     # Development agents
│   ├── product/         # Product & planning agents
│   └── specialized/     # Domain-specific agents
├── rules/               # Core rules library
│   ├── index.md         # Rules registry
│   ├── core/            # Base rules (always applied)
│   ├── development/     # Development-specific rules
│   ├── platforms/       # Platform-specific rules
│   └── workflows/       # Workflow rules
└── workflows/           # Standardized workflows
    ├── index.md         # Workflow registry
    ├── development/     # Development workflows
    ├── planning/        # Planning & brainstorm workflows
    └── integration/     # Integration workflows
```

## 🎯 Purpose

**Problem Solved**: Eliminates rule duplication across `.trae/`, `.cursor/`, `.kiro/`, `.qoder/`, and other IDE configurations.

**Benefits**:
- ✅ **Single Source of Truth**: All rules maintained in one place
- ✅ **Consistency**: Same behavior across all AI tools
- ✅ **Maintainability**: Update once, apply everywhere
- ✅ **Scalability**: Easy to add new IDEs or AI tools
- ✅ **Version Control**: Centralized rule versioning

## 🔗 IDE Integration

Each IDE configuration should link to `.god/index.md`:

```markdown
# IDE-Specific Config

<!-- Import universal rules -->
@import ".god/index.md"

<!-- IDE-specific overrides only -->
[IDE-specific rules here]
```

## 📋 Migration Status

- [ ] **Analysis**: Identify duplicate rules across IDEs
- [ ] **Structure**: Create .god/ directory structure
- [ ] **Migration**: Move common rules to .god/
- [ ] **Integration**: Update IDE configs to reference .god/
- [ ] **Validation**: Test consistency across all IDEs
- [ ] **Cleanup**: Remove duplicated rules from IDE folders

## 🚀 Quick Start

1. **For New Projects**: Start with `.god/index.md`
2. **For Existing Projects**: Follow migration guide
3. **For New IDEs**: Reference `.god/index.md` in your config

---

**🎯 One source, infinite possibilities. Consistent AI behavior across all development environments.**