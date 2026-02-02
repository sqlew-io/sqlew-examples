# 01-contradiction: Contradiction Detection

## Overview

Demo showing sqlew warning when a new policy contradicts a past Decision.

## Features Demonstrated

- `decision:set` - Recording decisions
- `decision:suggest` - Suggesting related decisions
- Contradiction detection and warning

## Story

1. Register a Decision: "Use dayjs for date handling"
2. Later, give an instruction: "Use date-fns for date handling"
3. sqlew detects the contradiction and warns

## Steps

### Step 1: Register the First Decision

Prompt:
```
We've decided to use dayjs for date handling.
It's lightweight and easy to migrate from moment.js.
Record this in sqlew.
```

Expected behavior:
- `decision:set` is called
- key: `date-utils/library` or similar
- value: `dayjs`
- reasoning contains the adoption rationale

### Step 2: Give a Contradicting Instruction

Prompt:
```
Make a plan: I want to use date-fns for date handling (tree-shaking support).
Check sqlew, if there's a conflict, ask which one to adopt.
```

Expected behavior:
- `decision:suggest` or `constraint:suggest` triggers
- Warning: "There's already a Decision to use dayjs"
- AI asks: "Which one should we adopt?"

## Highlight

> **"Auto-detect policy conflicts in your team"**
>
> Even if you forget past decisions and give contradicting instructions,
> sqlew references past Decisions and warns you.

## Initial Data

None (starts with empty DB)
