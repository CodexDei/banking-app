# Account Balance API Contract

## Endpoint

GET /api/v1/accounts/{accountNumber}/balance

## Description

Retrieves the available balance of an authorized
bank account from a simulated legacy banking system.

## Path Parameters

- accountNumber: String containing exactly 10 digits.

## Success Response — HTTP 200

{
"accountNumber": "0001234567",
"currency": "COP",
"availableBalance": 1250.75
}

## Error Responses

- 400: Invalid account number format.
- 401: Authentication required.
- 403: Account access denied.
- 404: Account not found.
- 503: Legacy banking system unavailable.

## Business Rules

- Only authorized users can consult an account.
- Monetary amounts must be handled using BigDecimal in Java.
- Account numbers must be treated as String.
- Legacy messages must be validated before conversion.
- No real banking credentials or customer data may be used.

## Implementation Status

Design phase. No endpoint implemented yet.
