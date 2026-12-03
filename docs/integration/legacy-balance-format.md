# Legacy Balance Message Contract

## Purpose

Define the fixed-width response message returned by
the simulated legacy core banking system.

## Message Format

Record length: 25 characters
Encoding: ASCII
Transport: To be defined in the implementation phase

## Field Definitions

| Field          | Position | Length | Format     |
| -------------- | -------- | ------ | ---------- |
| Account Number | 1-10     | 10     | Numeric    |
| Currency       | 11-13    | 3      | Alphabetic |
| Balance        | 14-25    | 12     | Numeric    |

## Sample Record

0001234567COP000000125075

## Parsing Rules

- The record must contain exactly 25 characters.
- The account number must contain exactly 10 digits.
- Currency must contain 3 uppercase letters.
- Balance must contain exactly 12 digits.
- Balance is represented in minor currency units.
- For this first version, COP uses 2 decimal places.
- Invalid records must be rejected.
- Monetary conversion must use BigDecimal.

## Expected JSON Representation

{
"accountNumber": "0001234567",
"currency": "COP",
"availableBalance": 1250.75
}

## Scope

This is an educational simulation of a legacy
banking integration format, not a real COBOL
copybook or a production banking protocol.
