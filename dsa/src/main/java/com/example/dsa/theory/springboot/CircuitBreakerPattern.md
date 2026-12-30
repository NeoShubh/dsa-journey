Circuit Breaker is a design pattern that prevents a service from repeatedly calling another service that is failing. Initially, the circuit remains in the Closed state and requests are allowed. If the number of failures exceeds a configured threshold, the circuit opens and immediately returns a fallback response instead of calling the failing service. After a configured wait time, it moves to the Half-Open state, where it allows only a few requests to check whether the service has recovered. If those requests succeed, the circuit closes again; otherwise, it reopens.

# Circuit Breaker Pattern in Spring Boot

## 1. What is Circuit Breaker?

Circuit Breaker is a design pattern used in microservices architecture to prevent repeated failures when communicating with another service.

It helps:
- Prevent cascading failures.
- Avoid unnecessary requests to an unhealthy service.
- Improve system stability.
- Provide fallback responses when a service is unavailable.

**Example:** In our Loan Processing Platform, Loan Service communicates with Document Service using Feign Client. If Document Service becomes unavailable, Circuit Breaker prevents repeated calls and can return a fallback response.

---

## 2. Three States of Circuit Breaker

### 1. CLOSED
- All requests are allowed.
- Circuit Breaker monitors successful and failed calls.
- If the failure rate crosses the configured threshold, it moves to OPEN.

### 2. OPEN
- Requests are not sent to the downstream service.
- Circuit Breaker immediately rejects calls with `CallNotPermittedException`.
- It remains open for the configured wait duration.

### 3. HALF-OPEN
- After the wait duration expires, Circuit Breaker moves to HALF-OPEN.
- It allows a limited number of test requests.
- If requests succeed, it moves to CLOSED.
- If requests fail beyond the configured threshold, it moves back to OPEN.

### State Flow

```text
        CLOSED
           |
    Failure threshold
       reached
           |
           v
         OPEN
           |
    Wait duration expires
           |
           v
       HALF-OPEN
        /     \
   Success   Failure
      |         |
      v         v
    CLOSED     OPEN
```

---

## 3. Sliding Window Types

Resilience4j provides two sliding window strategies to calculate the failure rate.

### A. Count-Based Sliding Window

It monitors the last N number of calls, regardless of how much time they take.

Example configuration:

```yaml
resilience4j:
  circuitbreaker:
    instances:
      documentService:
        slidingWindowType: COUNT_BASED
        slidingWindowSize: 10
        failureRateThreshold: 50
        minimumNumberOfCalls: 5
        waitDurationInOpenState: 10s
```

**How it works:**

Suppose `slidingWindowSize = 10`.

- Circuit Breaker monitors the last 10 calls.
- Out of 10 calls, 6 fail.
- Failure rate = 60%.
- If the minimum number of calls requirement is met and the failure rate reaches 50%, the circuit opens.

### B. Time-Based Sliding Window

It monitors calls made during a specific time duration rather than a fixed number of calls.

Example configuration:

```yaml
resilience4j:
  circuitbreaker:
    instances:
      documentService:
        slidingWindowType: TIME_BASED
        slidingWindowSize: 10
        failureRateThreshold: 50
        minimumNumberOfCalls: 5
        waitDurationInOpenState: 10s
```

**How it works:**

Suppose `slidingWindowSize = 10`.

- Circuit Breaker monitors calls made during the last 10 seconds.
- Suppose 10 calls happen during those 10 seconds.
- Out of 10 calls, 6 fail.
- Failure rate = 60%.
- Circuit opens if the minimum calls requirement is met and the threshold is reached.

### Difference Between Count-Based and Time-Based

| Count-Based | Time-Based |
|---|---|
| Monitors the last N calls. | Monitors calls during the last N seconds. |
| Window size represents number of calls. | Window size represents time duration in seconds. |
| Useful when you want to evaluate a fixed number of requests. | Useful when you want to monitor failures over a specific time period. |
| Example: Last 10 calls. | Example: Last 10 seconds. |

### When to Use What?

**Count-Based:**
- When you want to monitor a fixed number of requests.
- When you want to evaluate the last N requests.
- Example: Monitor the last 10 calls to Document Service.

**Time-Based:**
- When API traffic fluctuates.
- When you want to detect failures within a specific time period.
- Example: Monitor all Document Service calls made in the last 10 seconds.

---

## 4. Important Circuit Breaker Configuration Properties

| Property | Description |
|---|---|
| slidingWindowType | Defines COUNT_BASED or TIME_BASED. |
| slidingWindowSize | Number of calls or time duration to monitor. |
| failureRateThreshold | Failure percentage required to open the circuit. |
| minimumNumberOfCalls | Minimum calls required before calculating failure rate. |
| waitDurationInOpenState | How long the circuit remains OPEN. |
| permittedNumberOfCallsInHalfOpenState | Number of test calls allowed in HALF-OPEN. |
| slowCallDurationThreshold | Duration after which a call is considered slow. |
| slowCallRateThreshold | Percentage of slow calls that can trigger the circuit. |

---

## 5. What is Fallback?

Fallback is an alternative response provided when the downstream service fails or the Circuit Breaker prevents a call.

Example:

```java
@CircuitBreaker(
    name = "documentService",
    fallbackMethod = "documentFallback"
)
public List<Document> getDocuments(Long loanId) {
    return documentClient.getDocuments(loanId);
}

public List<Document> documentFallback(
        Long loanId, Throwable ex) {

    return Collections.emptyList();
}
```

**Working:**

1. Loan Service calls Document Service.
2. If Document Service fails, Circuit Breaker records the failure.
3. Fallback method is executed.
4. An empty list is returned instead of propagating the failure.

Note: Fallback methods should have compatible return types and parameters. The original method parameters must be followed by an exception parameter.

---

## 6. Circuit Breaker vs Retry

| Circuit Breaker | Retry |
|---|---|
| Prevents repeated calls to an unhealthy service. | Attempts a failed operation again. |
| Opens the circuit when failure thresholds are reached. | Retries based on configured attempts and wait intervals. |
| Protects downstream services. | Helps recover from temporary failures. |
| Used to avoid cascading failures. | Used to handle transient failures. |

Both can be used together, but retry should be configured carefully to avoid increasing the load on an already unhealthy service.

---

## 7. Circuit Breaker vs Rate Limiter

| Circuit Breaker | Rate Limiter |
|---|---|
| Monitors service failures and slow calls. | Controls the number of requests allowed. |
| Protects against unhealthy downstream services. | Protects services from excessive traffic. |
| Works based on failure and slow-call thresholds. | Works based on request limits and time periods. |
| Has CLOSED, OPEN and HALF-OPEN states. | Controls request access based on configured limits. |

---

## 8. Interview Questions

**Q1. Why do we need Circuit Breaker?**

To prevent repeated calls to an unhealthy service and avoid cascading failures in microservices.

**Q2. What happens when Circuit Breaker is OPEN?**

It blocks requests to the downstream service and rejects calls immediately.

**Q3. How does Circuit Breaker know when to close?**

After the configured wait duration, it enters HALF-OPEN and allows test requests. If they succeed, it moves to CLOSED.

**Q4. What is the difference between Count-Based and Time-Based?**

Count-Based monitors the last N calls, whereas Time-Based monitors calls made during a particular time duration.

**Q5. Can we use Retry and Circuit Breaker together?**

Yes. Retry handles temporary failures by attempting the call again, while Circuit Breaker prevents repeated calls when the downstream service is unhealthy.

**Q6. What is the difference between failure rate and slow call rate?**

- Failure rate measures the percentage of failed calls.
- Slow call rate measures the percentage of calls that exceed the configured slow-call duration threshold.

---

## 9. Practical Example from Loan Processing Platform

In our project:

- Loan Service communicates with Document Service using Feign Client.
- We configured Resilience4j Circuit Breaker for Document Service.
- We used COUNT_BASED sliding window with a size of 10.
- Failure rate threshold was configured to 50%.
- Wait duration in OPEN state was 10 seconds.
- HALF-OPEN allowed 3 test calls.
- Fallback returned an empty list when the Document Service call failed.

**Interview Explanation:**

"In our Loan Processing Platform, Loan Service communicates with Document Service through Feign Client. We implemented Resilience4j Circuit Breaker to prevent repeated calls when Document Service becomes unavailable. We configured a count-based sliding window of 10 calls with a 50% failure threshold. When the circuit opens, requests are blocked for 10 seconds. After that, it moves to HALF-OPEN and allows 3 test calls to check whether the service has recovered. We also implemented a fallback method to handle failures gracefully."