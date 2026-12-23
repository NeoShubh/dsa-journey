# Spring Boot – Request Flow

## 1. Complete Request Flow

When a client sends an HTTP request to a Spring Boot application, it generally follows this flow:

```text
Client Request
      |
    Filter
      |
DispatcherServlet
      |
   Interceptor
      |
   Controller
      |
    Service
      |
  Repository
      |
   Database
```

The response travels back in the reverse direction.

## 2. Filter

- Belongs to the **Servlet API**.
- Executes before the `DispatcherServlet`.
- Does not depend on Spring MVC.
- Intercepts incoming requests and outgoing responses.
- Commonly used for:
    - JWT validation
    - CORS
    - Request/Response logging
    - Security-related processing

**How does it work?**

A filter can inspect the request and decide whether to allow it to continue.

`chain.doFilter()` passes the request to the next filter or eventually to the DispatcherServlet.

For example, in our application, if the JWT token is invalid, the Spring Security filter rejects the request and typically returns `401 Unauthorized`. The request does not reach the DispatcherServlet or Controller.

## 3. DispatcherServlet

- It is the **Front Controller** of Spring MVC.
- Receives requests that pass through the filter chain.
- Identifies which controller method should handle the request.
- Uses:
    - `HandlerMapping` – Finds the appropriate controller and handler method.
    - `HandlerAdapter` – Invokes the selected handler.

After processing the request, it also helps generate the response.

For example, when we call `/api/loans/123`, DispatcherServlet identifies the controller method mapped to that endpoint.

## 4. Controller

- Handles incoming HTTP requests.
- Maps endpoints using annotations like `@GetMapping`, `@PostMapping`, etc.
- Receives request data using `@RequestBody`, `@PathVariable`, `@RequestParam`.
- Performs request validation.
- Delegates business logic to the Service layer.
- Returns the response.

The Controller should not contain complex business logic.

## 5. Service

- Contains the application's business logic.
- Handles business rules and processing.
- Coordinates calls to repositories or other services.
- Keeps the Controller separate from business logic.

For example, in our Loan Processing application, the Service layer handles loan processing and eligibility-related business logic.

## 6. Repository

- Responsible for database operations.
- Usually implemented using Spring Data JPA.
- Provides methods to save, retrieve, update and delete data.
- Hibernate commonly works as the JPA implementation and handles ORM.

For example:

```java
@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {
}
```

## 7. Response Flow

After the database operation:

1. Repository returns data to Service.
2. Service returns the result to Controller.
3. Controller returns the response to DispatcherServlet.
4. `HttpMessageConverter` (commonly Jackson for JSON) converts Java objects into JSON.
5. The response passes back through the filter chain to the client.

## 8. Filter vs Interceptor

### Filter

- Belongs to the Servlet API.
- Executes before DispatcherServlet.
- Does not depend on Spring MVC.
- Commonly used for JWT validation, CORS and request/response logging.

### Interceptor

- Belongs to Spring MVC.
- Executes after DispatcherServlet selects the handler, but before the controller executes.
- Depends on Spring MVC.
- Commonly used for logging, auditing and handler-specific checks.

### Important Interceptor Methods

1. `preHandle()` – Executes before the controller.
2. `postHandle()` – Executes after the controller, before response rendering.
3. `afterCompletion()` – Executes after request processing is completed.

### Difference Between Filter and Interceptor

| Filter | Interceptor |
|---|---|
| Servlet API | Spring MVC |
| Before DispatcherServlet | After DispatcherServlet selects the handler |
| Does not depend on Spring MVC | Depends on Spring MVC |
| JWT validation, CORS, logging | Logging, auditing, execution time |

**Important:** An Interceptor does not replace Spring Security filters for authentication.

## 9. Interview Answer – Filter vs Interceptor

"Filters belong to the Servlet API and execute before DispatcherServlet, whereas Interceptors belong to Spring MVC and execute after DispatcherServlet has selected the handler. Filters are commonly used for JWT validation and CORS, while Interceptors are useful for logging, auditing and handler-specific processing."