
# Spring Boot Microservices – Gateway, Service Discovery, Feign, Circuit Breaker and Retry

## 1. API Gateway

An API Gateway acts as a **single entry point** for clients to communicate with multiple microservices.

Instead of calling individual microservices directly, clients send requests to the gateway.

Example:

- `/api/auth` → Auth Service
- `/api/loans` → Loan Service
- `/api/documents` → Document Service

**Why do we use API Gateway?**

- Centralized routing.
- Authentication and authorization.
- Rate limiting.
- Logging and monitoring.
- Cross-cutting concerns.

## 2. Service Discovery (Eureka)

In microservices, service instances can have different IP addresses and ports.

Eureka helps services register themselves and discover other services dynamically.

Example:

- Loan Service registers with Eureka.
- Document Service registers with Eureka.
- Loan Service discovers Document Service using its service name instead of hardcoding its IP address.

**Why do we use Service Discovery?**

It avoids hardcoding service URLs and makes communication easier when service instances change or scale.

## 3. Feign Client

Feign makes communication between microservices easier.

Instead of manually writing HTTP requests, we define an interface.

Example:

```java
@FeignClient(name = "DOCUMENT-SERVICE")
public interface DocumentClient {

    @GetMapping("/api/documents/{loanId}")
    List<Document> getDocuments(@PathVariable Long loanId);
}
```

Loan Service can call Document Service through this interface.

**Benefits:**

- Less boilerplate code.
- Declarative HTTP communication.
- Integrates with service discovery.
- Supports load balancing when configured with Spring Cloud LoadBalancer.

## 4. Circuit Breaker (Resilience4j)

Suppose Document Service is down.

Loan Service keeps calling it repeatedly, wasting resources and potentially affecting the application.

A circuit breaker prevents repeated calls when a service is failing.

### Three States

**CLOSED**
- Requests are allowed normally.
- Failure statistics are monitored.

**OPEN**
- Requests are blocked temporarily.
- Calls are rejected immediately.
- Configured fallback can execute.

**HALF_OPEN**
- A limited number of test requests are allowed.
- Checks whether the service has recovered.

State transitions:

- CLOSED → OPEN: Failure threshold is reached.
- OPEN → HALF_OPEN: Wait duration expires.
- HALF_OPEN → CLOSED: Test requests succeed.
- HALF_OPEN → OPEN: Test requests fail.

### Project Configuration Example

- Sliding window size: 10 calls.
- Failure threshold: 50%.
- Open state duration: 10 seconds.
- Half-open permitted calls: 3.

### Fallback

When the circuit is OPEN or a call fails, a fallback can provide an alternative response.

In my project, the fallback returns an empty document list with a 503 response.

## 5. Retry

Retry means attempting a failed operation again.

Example:

Document Service temporarily fails due to a network issue. Loan Service retries the request.

### Why Limit Retries?

Unlimited retries can overwhelm an already failing service and make the outage worse.

We use limited retries with a delay between attempts.

Example:

- Maximum retries: 3.
- Delay: 1 second, 2 seconds, 4 seconds.
- This is called exponential backoff.

**Important points:**

- Retry is useful for temporary failures.
- Avoid retrying permanent failures.
- Retry only operations that are safe to repeat, or use idempotency protection.
- Limit retries to prevent excessive load.

## 6. Retry vs Circuit Breaker

| Retry | Circuit Breaker |
|---|---|
| Attempts the failed request again. | Stops calling a failing service temporarily. |
| Useful for temporary failures. | Useful when failures cross a configured threshold. |
| Uses retry attempts and delays. | Uses CLOSED, OPEN and HALF_OPEN states. |
| Can increase service load. | Helps prevent cascading failures. |

## 7. Interview Answer

"In my Loan Processing Platform, I use Spring Cloud Gateway as a single entry point for incoming requests. Eureka handles service registration and discovery. For communication between services, I use OpenFeign instead of manually writing HTTP calls.

I have also implemented Resilience4j Circuit Breaker and Retry. Circuit Breaker prevents repeated calls to an unhealthy service and provides time for recovery, while Retry handles temporary failures using limited attempts and backoff."

## Quick Revision

| Concept | Purpose |
|---|---|
| API Gateway | Single entry point for microservices |
| Eureka | Service registration and discovery |
| Feign Client | Declarative HTTP communication |
| Circuit Breaker | Prevents repeated calls to failing services |
| Retry | Reattempts temporary failures |
| Fallback | Provides an alternative response when a call fails |
