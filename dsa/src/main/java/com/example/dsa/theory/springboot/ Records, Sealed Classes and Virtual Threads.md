

# Java 17 and 21 – Records, Sealed Classes and Virtual Threads

## 1. Records (Java 16+, finalized)

A **record** is a special type of class used to store data. It reduces boilerplate code.

Normally, if you create a DTO, you write fields, constructor, getters, `equals()`, `hashCode()` and `toString()`.

With records, Java generates these automatically.

### Traditional class

```java
public class LoanDTO {
    private final Long loanId;
    private final String status;

    public LoanDTO(Long loanId, String status) {
        this.loanId = loanId;
        this.status = status;
    }

    public Long getLoanId() {
        return loanId;
    }

    public String getStatus() {
        return status;
    }
}
```

### Using a record

```java
public record LoanDTO(Long loanId, String status) {}
```

Usage:

```java
LoanDTO loan = new LoanDTO(101L, "APPROVED");

System.out.println(loan.loanId());
System.out.println(loan.status());
```

### Important points

- Records automatically generate a constructor, accessors, `equals()`, `hashCode()` and `toString()`.
- Record components are final.
- Records cannot extend another class, but can implement interfaces.
- Records are shallowly immutable. If a component references a mutable object, that object can still be modified.

**Project example:** Use records for API request/response DTOs where you want to carry data without writing boilerplate.

---

## 2. Sealed Classes (Java 17)

Sealed classes restrict which classes can extend or implement them.

In simple words, you control who is allowed to inherit a class.

### Example

```java
public sealed class LoanStatus
        permits Approved, Rejected, Pending {
}

final class Approved extends LoanStatus {
}

final class Rejected extends LoanStatus {
}

final class Pending extends LoanStatus {
}
```

Here, only `Approved`, `Rejected` and `Pending` can extend `LoanStatus`.

### Three permitted subclass options

Every direct subclass must declare one of these:

| Keyword | Meaning |
|---|---|
| `final` | Cannot be extended further |
| `sealed` | Can be extended by specifically permitted classes |
| `non-sealed` | Removes the inheritance restriction for that subclass |

Example:

```java
public sealed class Loan
        permits PersonalLoan, BusinessLoan {
}

public final class PersonalLoan extends Loan {
}

public non-sealed class BusinessLoan extends Loan {
}
```

**Why use sealed classes?**

- Restrict inheritance.
- Improve control over class hierarchies.
- Make domain models more predictable.
- Work well with pattern matching and exhaustive switch expressions.

---

## 3. Virtual Threads (Java 21)

Virtual threads are lightweight threads managed by the JVM rather than being directly tied one-to-one to operating-system threads.

Traditional platform threads are relatively expensive, so handling thousands of concurrent blocking requests can consume significant resources.

Virtual threads make it easier to handle many concurrent tasks, especially I/O-heavy workloads.

### Traditional thread

```java
Thread thread = new Thread(() -> {
    System.out.println("Processing loan");
});

thread.start();
```

### Virtual thread

```java
Thread.startVirtualThread(() -> {
    System.out.println("Processing loan");
});
```

### Using an executor

```java
try (var executor =
        Executors.newVirtualThreadPerTaskExecutor()) {

    executor.submit(() -> {
        System.out.println("Processing loan");
    });
}
```

### How do they help?

Imagine your Loan Service receives thousands of requests.

Some requests wait for:
- Database responses.
- Document Service API responses.
- External verification services.

With traditional platform threads, blocking operations can occupy expensive OS-backed threads.

Virtual threads allow the JVM to suspend a virtual thread during supported blocking operations and reuse its underlying platform thread for other work.

### Important interview points

- Virtual threads were finalized in Java 21.
- They are lightweight and suitable for high-concurrency I/O-bound workloads.
- They don't make CPU-intensive tasks execute faster.
- They are not a replacement for database connection pools or external-service limits.
- Don't pool virtual threads; generally create one per task.

---

## 4. Quick Comparison

| Feature | Java version | Main purpose |
|---|---|---|
| Records | Java 16 | Reduce boilerplate for data carriers |
| Sealed classes | Java 17 | Restrict inheritance |
| Virtual threads | Java 21 | Handle high concurrency efficiently |

---

## 5. Interview Question – Virtual Threads

**Question:** Your Loan Service receives 5,000 requests, and most spend time waiting for database or external API responses. Why might virtual threads be a better fit than creating 5,000 traditional platform threads?

**Answer:**

"Virtual threads are lightweight and managed by the JVM, so they consume fewer resources than traditional platform threads. When a request waits for I/O operations like database or API calls, the virtual thread can be suspended, allowing its underlying platform thread to handle other tasks. This helps the application handle thousands of concurrent requests efficiently."

