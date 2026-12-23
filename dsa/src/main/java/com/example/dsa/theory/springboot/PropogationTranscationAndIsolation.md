# Spring Boot – Transaction Propagation and Isolation Levels

## 1. What is a Transaction?

A transaction is a group of database operations that should succeed or fail together.

Example: Approving a loan involves:

1. Updating loan status to `APPROVED`.
2. Deducting the processing fee from the applicant's account.

Both operations should succeed. If fee deduction fails, loan approval should also roll back.

We use `@Transactional` for this.

```java
@Transactional
public void approveLoan(Long loanId) {
    loanRepository.updateStatus(loanId, "APPROVED");
    accountRepository.deductProcessingFee(loanId);
}
```

### ACID Properties

- **Atomicity:** All operations succeed or all fail.
- **Consistency:** Database remains valid.
- **Isolation:** Concurrent transactions don't interfere improperly.
- **Durability:** Committed changes are saved.

---

# 2. Transaction Propagation

Transaction propagation defines how a transaction behaves when one transactional method calls another transactional method.

Example:

`LoanService` calls `NotificationService`, and both methods have `@Transactional`.

The question is: Should the second method use the existing transaction or create a new one?

### 1. REQUIRED (Default)

- If a transaction already exists, join it.
- If no transaction exists, create a new one.

```java
@Transactional
public void approveLoan() {
    loanRepository.save(loan);
    notificationService.sendNotification();
}
```

If `sendNotification()` also uses `REQUIRED`, it joins the existing transaction.

If the transaction rolls back, both operations roll back, assuming they participate in the same transaction manager.

### 2. REQUIRES_NEW

- Always creates a new transaction.
- Suspends the existing transaction temporarily.
- The new transaction commits or rolls back independently.

Example: Saving an audit record independently of the loan approval transaction.

```java
@Transactional(propagation = Propagation.REQUIRES_NEW)
public void saveAuditLog() {
    auditRepository.save(audit);
}
```

Even if the outer loan transaction rolls back, the audit transaction can remain committed.

### 3. SUPPORTS

- Joins an existing transaction if available.
- Otherwise executes without a transaction.

### 4. MANDATORY

- Must have an existing transaction.
- Throws an exception if no transaction exists.

### 5. NOT_SUPPORTED

- Executes without a transaction.
- Suspends an existing transaction if one exists.

### 6. NEVER

- Must execute without a transaction.
- Throws an exception if a transaction already exists.

### 7. NESTED

- Runs within a nested transaction using a savepoint, where supported.
- Can roll back the nested portion without necessarily rolling back the outer transaction.

### Transaction Propagation Summary

| Propagation | Behaviour |
|---|---|
| REQUIRED | Join existing or create new |
| REQUIRES_NEW | Always create a new transaction |
| SUPPORTS | Join if available |
| MANDATORY | Existing transaction required |
| NOT_SUPPORTED | Execute without transaction |
| NEVER | Reject if transaction exists |
| NESTED | Execute using a savepoint, if supported |

**Interview focus:** Understand `REQUIRED` and `REQUIRES_NEW` particularly well.

---

# 3. Transaction Isolation Levels

Transaction isolation controls how multiple transactions see each other's database changes when they execute concurrently.

Imagine two users accessing the same loan record at the same time.

- Transaction A = Loan Officer
- Transaction B = Credit Officer

There are three important problems that can occur.

## A. Dirty Read

A transaction reads data that another transaction has modified but not committed yet.

Example:

1. Transaction A changes loan amount from ₹5 lakh to ₹7 lakh.
2. Transaction A has not committed yet.
3. Transaction B reads the loan amount as ₹7 lakh.
4. Transaction A rolls back.

**Problem:** Transaction B read data that was never committed.

This is called a Dirty Read.

`READ_COMMITTED` and higher isolation levels prevent it.

## B. Non-Repeatable Read

The same transaction reads the same row twice but gets different values because another transaction committed an update in between.

Example:

1. Transaction A reads loan amount = ₹5 lakh.
2. Transaction B updates loan amount to ₹8 lakh and commits.
3. Transaction A reads the same loan amount again = ₹8 lakh.

**Problem:** Transaction A got two different values for the same row.

This is called a Non-Repeatable Read.

`REPEATABLE_READ` and `SERIALIZABLE` prevent it.

## C. Phantom Read

A transaction executes the same query twice but gets a different number of rows because another transaction inserted or deleted matching records and committed.

Example:

Transaction A executes:

```sql
SELECT * FROM loans
WHERE status = 'PENDING';
```

It gets 5 records.

Transaction B inserts another pending loan and commits.

Transaction A executes the same query again and gets 6 records.

**Problem:** A new row appeared in the query result.

This is called a Phantom Read.

`SERIALIZABLE` prevents phantom reads.

---

# 4. Four Isolation Levels

## 1. READ_UNCOMMITTED

- Allows reading uncommitted data.
- Dirty reads are possible.
- Non-repeatable reads are possible.
- Phantom reads are possible.

## 2. READ_COMMITTED

- A transaction can only read committed data.
- Prevents dirty reads.
- Non-repeatable reads are possible.
- Phantom reads are possible.

## 3. REPEATABLE_READ

- Reading the same row multiple times gives the same committed value within the transaction.
- Prevents dirty reads.
- Prevents non-repeatable reads.
- Phantom reads may still occur depending on the database.

## 4. SERIALIZABLE

- Strictest isolation level.
- Transactions behave as though they are executing one after another.
- Prevents dirty reads.
- Prevents non-repeatable reads.
- Prevents phantom reads.

However, it can reduce performance and concurrency because of additional locking or conflict handling.

### Isolation Level Comparison

| Isolation Level | Dirty Read | Non-Repeatable Read | Phantom Read |
|---|---|---|---|
| READ_UNCOMMITTED | Possible | Possible | Possible |
| READ_COMMITTED | Prevented | Possible | Possible |
| REPEATABLE_READ | Prevented | Prevented | Possible* |
| SERIALIZABLE | Prevented | Prevented | Prevented |

*This is the standard SQL isolation-level model. Actual behaviour can differ between database implementations.*

---

# 5. Difference Between the Three Read Problems

| Problem | Meaning | Example |
|---|---|---|
| Dirty Read | Reading uncommitted changes | Reading ₹7 lakh before another transaction rolls back |
| Non-Repeatable Read | Same row, different column value | Loan amount changes from ₹5 lakh to ₹8 lakh |
| Phantom Read | Same query, different number of matching rows | Pending loans increase from 5 to 6 |

**Easy way to remember:**

- Dirty Read → Uncommitted data.
- Non-Repeatable Read → Same row, different value.
- Phantom Read → Different number of rows.

---

# 6. Configuring Transactions in Spring Boot

We can configure propagation and isolation using `@Transactional`.

```java
@Transactional(
    propagation = Propagation.REQUIRES_NEW,
    isolation = Isolation.READ_COMMITTED
)
public void processLoan() {
    // Database operations
}
```

### Default Values

- Propagation = `REQUIRED`
- Isolation = `DEFAULT` (uses the database's default isolation level).

### Available Isolation Options

```java
Isolation.DEFAULT
Isolation.READ_UNCOMMITTED
Isolation.READ_COMMITTED
Isolation.REPEATABLE_READ
Isolation.SERIALIZABLE
```

### Rollback Behaviour

By default, Spring rolls back transactions for unchecked exceptions (`RuntimeException` and `Error`), not all checked exceptions.

We can customize this using `rollbackFor`.

```java
@Transactional(rollbackFor = Exception.class)
public void approveLoan() throws Exception {
    // Database operations
}
```

---

# 7. Interview Questions

**Q1. What is transaction propagation?**

It defines how a transaction behaves when one transactional method calls another transactional method.

**Q2. Difference between REQUIRED and REQUIRES_NEW?**

REQUIRED joins an existing transaction or creates one if unavailable. REQUIRES_NEW always creates a new transaction and suspends the existing one.

**Q3. What is transaction isolation?**

It controls how concurrent transactions interact with each other's database changes.

**Q4. What is a Dirty Read?**

Reading uncommitted data from another transaction.

**Q5. What is a Non-Repeatable Read?**

Reading the same row twice and getting different values because another transaction committed an update.

**Q6. What is a Phantom Read?**

Executing the same query twice and getting a different number of matching rows because another transaction inserted or deleted records.

**Q7. Which is the strictest isolation level?**

SERIALIZABLE. It provides the strongest isolation but can reduce concurrency and performance.

**Q8. What is the default propagation in Spring?**

`Propagation.REQUIRED`.

**Q9. What is the default isolation in Spring?**

`Isolation.DEFAULT`, which uses the database's configured default isolation level.