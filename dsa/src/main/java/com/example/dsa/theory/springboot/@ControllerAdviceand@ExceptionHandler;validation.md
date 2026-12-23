# Spring Boot – @ControllerAdvice, @ExceptionHandler and Validation

## 1. Problem: Why do we need Exception Handling?

Suppose we have a loan API:

```java
@GetMapping("/{id}")
public Loan getLoan(@PathVariable Long id) {
    return loanService.getLoan(id);
}
```

If loan ID `100` doesn't exist, the service throws an exception.

```java
throw new RuntimeException("Loan not found");
```

We want to return a meaningful response instead of a generic error.

```json
{
    "message": "Loan not found",
    "status": 404
}
```

## 2. @ExceptionHandler

- Handles a specific exception.
- Defines how the application should respond when that exception occurs.
- Can be placed inside a Controller or a `@ControllerAdvice` class.

Example:

```java
@ExceptionHandler(RuntimeException.class)
public ResponseEntity<String> handleException(RuntimeException ex) {
    return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(ex.getMessage());
}
```

**Note:** When placed inside a Controller, it handles exceptions locally within that Controller.

## 3. @ControllerAdvice

- Provides centralized exception handling across multiple Controllers.
- Avoids writing the same exception-handling methods in every Controller.
- Works with `@ExceptionHandler`.

Example:

```java
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleNotFound(
            ResourceNotFoundException ex) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ex.getMessage());
    }
}
```

Whenever a Controller throws `ResourceNotFoundException`, this handler can catch it and return a 404 response.

**Important:**

`@RestControllerAdvice` is a combination of `@ControllerAdvice` and `@ResponseBody`. It writes the response directly to the response body, commonly as JSON.

### Difference

| @ExceptionHandler | @ControllerAdvice |
|---|---|
| Handles specific exceptions | Provides centralized handling |
| Can be used inside a Controller | Applies across multiple Controllers |
| Defines exception-handling logic | Makes that logic globally available |

## 4. Validation in Spring Boot

Suppose our Loan API accepts this request:

```json
{
    "applicantName": "",
    "loanAmount": -5000
}
```

We want to reject invalid input before executing business logic.

Spring Boot supports Bean Validation through annotations.

### Common Validation Annotations

| Annotation | Meaning |
|---|---|
| `@NotNull` | Value cannot be null |
| `@NotEmpty` | Cannot be null or empty |
| `@NotBlank` | Cannot be null, empty or whitespace-only |
| `@Min(1000)` | Number must be at least 1000 |
| `@Max(1000000)` | Number must not exceed 1000000 |
| `@Positive` | Number must be greater than zero |
| `@Email` | Must have a valid email format |

### Difference Between @NotNull, @NotEmpty and @NotBlank

| Input | @NotNull | @NotEmpty | @NotBlank |
|---|---|---|---|
| `null` | Invalid | Invalid | Invalid |
| `""` | Valid | Invalid | Invalid |
| `"   "` | Valid | Valid | Invalid |
| `"Shubham"` | Valid | Valid | Valid |

**Remember:**

- `@NotNull` → Must have an object.
- `@NotEmpty` → Must contain at least one character or element.
- `@NotBlank` → Must contain at least one non-whitespace character.

### 5. What is @Valid?

- `@Valid` triggers Bean Validation on an incoming object.
- Annotations like `@NotBlank`, `@NotNull`, `@Min` and `@Max` define the actual validation rules.
- Without `@Valid`, these constraints are not automatically triggered through Spring's request-body validation mechanism.

**Example:**

DTO:

```java
public class LoanRequest {

    @NotBlank(message = "Applicant name is required")
    private String applicantName;

    @Min(value = 1000, message = "Minimum loan amount is 1000")
    @Max(value = 1000000, message = "Maximum loan amount is 1000000")
    private double loanAmount;
}
```

Controller:

```java
@PostMapping("/apply")
public ResponseEntity<String> applyLoan(
        @Valid @RequestBody LoanRequest request) {

    return ResponseEntity.ok("Loan applied");
}
```

### How does validation work?

1. Client sends an HTTP request.
2. Spring converts JSON into the `LoanRequest` DTO.
3. `@Valid` triggers validation.
4. Spring checks all the validation constraints.
5. If validation fails, Spring typically throws `MethodArgumentNotValidException`.
6. The Controller method does not execute.

## 6. Handling Validation Exceptions Globally

We can handle validation errors using `@ControllerAdvice` and `@ExceptionHandler`.

```java
@ExceptionHandler(MethodArgumentNotValidException.class)
public ResponseEntity<String> handleValidation(
        MethodArgumentNotValidException ex) {

    String error = ex.getBindingResult()
            .getFieldErrors()
            .get(0)
            .getDefaultMessage();

    return ResponseEntity
            .badRequest()
            .body(error);
}
```

This returns the validation error message with HTTP status `400 Bad Request`.

## 7. Interview Questions

**Q1. What is the difference between @ControllerAdvice and @ExceptionHandler?**

`@ExceptionHandler` defines how a particular exception is handled, while `@ControllerAdvice` provides centralized exception handling across multiple Controllers.

**Q2. What does @Valid do?**

`@Valid` triggers Bean Validation on an incoming DTO. Constraints like `@NotBlank`, `@Min` and `@Max` define the actual validation rules.

**Q3. What happens when validation fails?**

For a `@Valid @RequestBody`, Spring typically throws `MethodArgumentNotValidException` before executing the Controller method.

**Q4. What is the difference between @NotEmpty and @NotBlank?**

`@NotEmpty` rejects null and empty values but accepts whitespace-only strings. `@NotBlank` also rejects whitespace-only strings.