# Booking Time Processing Specification

## Overview

Implement time processing features for the booking system.

## Functional Requirements

### formatBookingTime(date: Date): string
- Display booking time in "YYYY-MM-DD HH:mm" format

### parseBookingTime(input: string): Date
- Parse booking time from string

### addHours(date: Date, hours: number): Date
- Add hours to booking time

### isSameBookingDay(date1: Date, date2: Date): boolean
- Determine if same booking day

## Implementation Guidelines

- Place in src/booking/booking-time.ts
