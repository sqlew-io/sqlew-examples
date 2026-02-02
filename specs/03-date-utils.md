# Date Utilities Specification

## Overview

Implement date processing utilities used throughout the application.

## Functional Requirements

### formatDate(date: Date, format: string): string
- Format a date as a string with the specified format
- Format examples: "YYYY-MM-DD", "YYYY/MM/DD HH:mm"

### parseDate(input: string): Date
- Convert ISO8601 or "YYYY-MM-DD" format string to Date
- Throw exception for invalid input

### addDays(date: Date, days: number): Date
- Return a new Date with the specified days added
- Negative values for subtraction

### isSameDay(date1: Date, date2: Date): boolean
- Determine if two dates are the same day
- Ignore time component

## Implementation Guidelines

- Use dayjs (lightweight, moment.js compatible)
- Implement as pure functions (no side effects)
- Place in src/utils/date-utils.ts
