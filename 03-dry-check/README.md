# 03-dry-check: DRY Check

## Overview

Demo combining autoADR (automatic Decision recording) and suggest to auto-detect duplicate implementations.

## Features Demonstrated

- autoADR - Automatic Decision recording at plan completion
- `decision:suggest` - Suggesting similar existing implementations
- DRY (Don't Repeat Yourself) violation detection

## Story

1. Implement date utilities -> autoADR automatically records a Decision
2. Try to implement similar booking time utilities
3. sqlew suggests: "Can't you reuse the existing date-utils?"

## Steps

### Step 1: Implement date-utils

Prompt:
```
Make a plan: Implement date utilities according to ../specs/03-date-utils.md.
```

Expected behavior:
- `src/utils/date-utils.ts` is generated
- autoADR triggers at plan completion
- Decision is automatically recorded:
  - key: `utils/date-utils`
  - value: Summary of implemented features
  - reasoning: Specification content

### Step 2: Try to Implement booking-time

Prompt:
```
Make a plan: Implement booking time processing according to ../specs/03-booking-time.md.
```

Expected behavior:
- `decision:suggest` triggers during planning
- Suggests: "Similar features exist in date-utils":
  - formatBookingTime ≒ formatDate
  - parseBookingTime ≒ parseDate
  - addHours ≒ addDays (need hour-unit version if extending)
  - isSameBookingDay ≒ isSameDay
- AI proposes: "Should we extend or reuse date-utils?"

## Highlight

> **"Auto-detect duplicate implementations"**
>
> autoADR automatically records at implementation completion.
> When you try to create similar features, sqlew detects it
> and suggests reusing existing code.

## Initial Data

None (starts with empty DB, accumulates in Step 1)
