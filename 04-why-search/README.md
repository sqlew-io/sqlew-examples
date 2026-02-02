# 04-why-search: "Why?" Search

## Overview

Demo searching "Why is it like this?" in legacy code with sqlew.
**Design intent that git blame can't provide** - answered instantly.

## Background: AI and Comments

```java
// Return value is decimal
public String magic_number(int number, String append_num)
```

- Human: "What???"
- AI: "I see, it returns a decimal!" (naively believes it)

**AI cannot detect lies in comments.**
When variable names/comments diverge from implementation, AI gets confused.

sqlew records intent **outside the code**, so
AI only references "decisions explicitly left by implementers".

## Legacy Code

See `src/legacy/PriceCalculator.java` - A price calculator with seemingly odd implementation choices.

## Pre-registered Decisions

| key | value | reasoning |
|-----|-------|-----------|
| `legacy/price-calculator/return-type` | `String` | External system (sales management) only accepts strings via SOAP. Internal calc uses double, but interface is unified as string. Recognized as technical debt since 2019. |
| `legacy/price-calculator/discount-code` | `String type input` | Callback from external coupon system is string. Validated numeric string is expected. Type conversion done on receiver side by design. |
| `legacy/price-calculator/prices-csv` | `Comma-separated string` | Import format from legacy batch system is CSV. Avoids array conversion cost, receives as-is. Planned migration to List<Integer> in future. |

## Steps

### Step 1: Ask About the Code

Prompt:
```
Look at src/legacy/PriceCalculator.java.
Why does calculateWithTax return String?
Search the reason in sqlew.
```

Expected behavior:
- `decision:suggest` or `decision:get` searches
- key: `legacy/price-calculator/return-type` hits
- AI answers:
  "Because the external sales management system only accepts strings via SOAP.
   It's been recognized as technical debt since 2019."

### Step 2: Ask Another Question

Prompt:
```
Why is discountCode in applyDiscount a String?
It should normally be int.
Search the reason in sqlew.
```

Expected behavior:
- `legacy/price-calculator/discount-code` hits
- AI answers:
  "Because the callback from the external coupon system is in string format.
   Validated numeric strings are expected,
   and type conversion is done on the receiver side by design."

### Step 3: Request Refactoring Proposal

Prompt:
```
Make a plan: I want to refactor this PriceCalculator.
Referring to sqlew Decisions, propose improvements while maintaining compatibility.
```

Expected behavior:
- References all 3 Decisions
- Compatibility-aware improvement proposal:
  - Internal methods with proper types
  - Separate adapter methods for external integration
  - Phased migration plan

## Highlight

> **"Design intent search beyond git blame"**
>
> The commit message just says "fix".
> Comments are lying. Variable names are meaningless.
>
> sqlew instantly answers "Why is it like this?"
> AI references intent outside the code,
> enabling accurate background explanation and refactoring proposals.

## Initial Data

`sqlew.db` containing the 3 Decisions above (to be populated).
