# REST APIs – PUT vs PATCH, Idempotency and Status Codes

## 1. PUT vs PATCH

Both are HTTP methods used to update existing resources, but they differ in how they update the resource.

### PUT – Full Update

- Used to replace the resource with the supplied representation.
- Usually sends the complete object.
- Generally idempotent.

Example:

```http
PUT /api/loans/101
```

```json
{
    "applicantName": "Shubham",
    "loanAmount": 700000,
    "status": "APPROVED"
}
```

The intention is to replace the existing loan representation with the supplied data.

### PATCH – Partial Update

- Used to update specific fields of a resource.
- Sends only the fields that need to be changed.
- Idempotency depends on how the operation is implemented.

Example:

```http
PATCH /api/loans/101
```

```json
{
    "status": "APPROVED"
}
```

Only the loan status is updated. Other fields remain unchanged.

### Difference Between PUT and PATCH

| PUT | PATCH |
|---|---|
| Full resource update | Partial resource update |
| Usually sends complete representation | Sends only fields to update |
| Idempotent | Not necessarily idempotent |
| Commonly used for replacing a resource | Commonly used for modifying selected fields |

## 2. What is Idempotency?

An operation is idempotent if performing the same request multiple times produces the same final result as performing it once.

### Example – PUT

```http
PUT /api/loans/101
```

```json
{
    "status": "APPROVED"
}
```

If we send this request five times, the final loan status remains `APPROVED`.

Therefore, PUT is idempotent.

**Important:** The request may execute five times on the server, but the final resource state remains unchanged after the first successful update.

### Example – POST

```http
POST /api/loans/101/payments
```

```json
{
    "amount": 5000
}
```

If we send this request five times, we might create five payments.

Therefore, POST is generally not idempotent.

### HTTP Methods and Idempotency

| HTTP Method | Idempotent? |
|---|---|
| GET | Yes |
| PUT | Yes |
| PATCH | Depends on implementation |
| POST | Generally no |
| DELETE | Yes |

## 3. Idempotency Key

An idempotency key prevents duplicate operations, especially in payment and banking systems.

### Problem

Suppose a user sends a payment request, but the API response is delayed.

The user retries the same request, and the server may process the payment twice.

### Solution – Idempotency Key

- Client generates a unique key for each payment request.
- Server stores that key along with the payment result.
- The client will have single key means same key will be used for his transcation
- If the same key is received again, the server returns the previous result instead of processing the payment again.

Example:

```http
POST /api/payments
Idempotency-Key: payment-12345
```

Even if the client sends this request five times with the same key, only one payment should be processed.
# Idempotency Key – Identifying Same vs New Transactions

## 1. How do we determine whether a request is for the same transaction or a new transaction?

The **frontend determines this based on the payment action**, not by comparing the transaction amount.

### Example Flow

1. Customer clicks **Pay ₹5,000**.
2. Frontend generates an idempotency key, such as `TXN-123`.
3. If the request times out or fails due to a network issue, the frontend retries using the same key: `TXN-123`.
4. If the customer intentionally clicks **Pay Again** to initiate another payment, the frontend generates a new key: `TXN-456`.

## 2. Backend Responsibility

- **Same idempotency key:** Return the existing transaction result without processing the payment again.
- **New idempotency key:** Process it as a new transaction.

## 3. Important Points

- Don't generate a new key just because the previous request timed out. The first payment might already have succeeded.
- Generate a new key only when the customer initiates a genuinely new transaction.
- The frontend should reuse the same key for retries.
- The backend should store idempotency keys and transaction results to prevent duplicate processing.
- In real payment systems, the key is usually associated with a unique payment attempt or order created by the application.

## 4. Interview Answer

We generate an idempotency key when a customer initiates a payment. If the same request is retried due to a timeout or network failure, we reuse the same key. If the customer initiates a new payment, we generate a new key. The backend checks this key to prevent duplicate transactions.
**Interview Answer:**

"We can prevent duplicate payments using an idempotency key. The client sends a unique key with the request, and the server stores it. If the same key is received again, the server returns the previous response without processing the payment again."

## 4. Common HTTP Status Codes

| Status Code | Meaning | Example |
|---|---|---|
| 200 | OK | Successful GET, PUT or PATCH |
| 201 | Created | Loan application created |
| 204 | No Content | Successful DELETE |
| 400 | Bad Request | Invalid request validation |
| 401 | Unauthorized | Invalid or missing JWT |
| 403 | Forbidden | User lacks permission |
| 404 | Not Found | Loan ID doesn't exist |
| 405 | Method Not Allowed | Unsupported HTTP method |
| 409 | Conflict | Duplicate application |
| 500 | Internal Server Error | Unexpected server error |
| 503 | Service Unavailable | Downstream service unavailable |

### Important: 401 vs 403

- **401 Unauthorized:** Authentication problem – Who are you?
- **403 Forbidden:** Authorization problem – You are authenticated, but don't have permission.

Examples:

- Invalid JWT → `401 Unauthorized`
- Valid JWT but missing ADMIN role → `403 Forbidden`

## 5. Interview Questions

**Q1. What is the difference between PUT and PATCH?**

PUT is generally used to replace the complete resource, whereas PATCH updates only specific fields.

**Q2. What is idempotency?**

An operation is idempotent if repeating the same request multiple times produces the same final result as performing it once.

**Q3. Is PATCH idempotent?**

Not necessarily. It depends on the operation. For example, setting a status to APPROVED is idempotent, but incrementing an amount is not.

**Q4. How do you prevent duplicate payment requests?**

We use an idempotency key. The server stores the key and previous result, preventing the same payment from being processed again.

**Q5. Difference between 401 and 403?**

401 means the user is not properly authenticated, while 403 means the user is authenticated but doesn't have sufficient permissions.