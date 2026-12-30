# Difference Between @Controller and @RestController

## 1. @Controller

`@Controller` is used in Spring MVC applications where we generally return a **view (HTML page)**.

### Example

```java
@Controller
public class UserController {

    @GetMapping("/user")
    public String getUser() {
        return "user";
    }
}
```

### Internal Working

When a request comes to `/user`:

1. Request first reaches `DispatcherServlet`.
2. `DispatcherServlet` identifies the appropriate controller using `HandlerMapping`.
3. `HandlerAdapter` invokes the controller method.
4. Controller returns `"user"`.
5. Spring treats this string as a logical view name.
6. `ViewResolver` finds the corresponding view.
7. The view is rendered and returned as an HTTP response.

### Flow

```text
HTTP Request
     |
DispatcherServlet
     |
HandlerMapping / HandlerAdapter
     |
@Controller method
     |
ViewResolver
     |
HTML Response
```

---

## 2. @RestController

`@RestController` is used to develop REST APIs where we return data directly, generally in JSON format.

### Example

```java
@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return new User(id, "Shubham");
    }
}
```

### Internal Working

When a request comes to `/api/users/1`:

1. Request reaches `DispatcherServlet`.
2. Spring identifies the appropriate controller method.
3. `HandlerAdapter` invokes the method.
4. The method returns a `User` object.
5. Because `@RestController` includes `@ResponseBody`, Spring does not treat the return value as a view name.
6. `HttpMessageConverter` converts the Java object into JSON.
7. JSON is written directly to the HTTP response.

### Flow

```text
HTTP Request
     |
DispatcherServlet
     |
HandlerMapping / HandlerAdapter
     |
@RestController method
     |
HttpMessageConverter (Jackson)
     |
JSON Response
```

---

## 3. What is @ResponseBody?

`@ResponseBody` tells Spring:

**Don't interpret the returned value as a view name. Write the returned value directly into the HTTP response body.**

### Example

```java
@Controller
public class UserController {

    @GetMapping("/user")
    @ResponseBody
    public User getUser() {
        return new User(1L, "Shubham");
    }
}
```

This works like a `@RestController` method.

---

## 4. What is HttpMessageConverter?

`HttpMessageConverter` is responsible for converting Java objects into HTTP response formats and vice versa.

For example:

- Java object → JSON response.
- JSON request → Java object.

Spring Boot commonly uses Jackson's JSON message converter for JSON conversion.

### Example

```java
@PostMapping("/users")
public User createUser(@RequestBody User user) {
    return userService.save(user);
}
```

Here:

- `@RequestBody` uses an HTTP message converter to convert incoming JSON into a Java object.
- The return value uses an HTTP message converter to convert the Java object into JSON because this is a `@RestController`.

---

## 5. Important Differences

| Feature | @Controller | @RestController |
|---|---|---|
| Main purpose | MVC applications | REST APIs |
| Default return handling | View name | Response body |
| @ResponseBody | Not included | Included |
| JSON response | Requires @ResponseBody | Supported by default |
| ViewResolver | Used for view-returning methods | Not used for ordinary response-body methods |
| HttpMessageConverter | Used with @ResponseBody | Used for response conversion |
| Common use | Thymeleaf, JSP | React, Angular, mobile apps |

---

## 6. Can We Return JSON from @Controller?

Yes. We just need `@ResponseBody`.

```java
@Controller
public class TestController {

    @GetMapping("/test")
    @ResponseBody
    public Map<String, String> test() {
        return Map.of("message", "Hello");
    }
}
```

---

## 7. Interview Questions

**Q1. Is @RestController a combination of two annotations?**

Yes. It is meta-annotated with `@Controller` and `@ResponseBody`.

**Q2. Does @RestController always return JSON?**

No. It returns the response body. The actual format depends on the configured HTTP message converter and content negotiation. It can return JSON, XML, text, etc.

**Q3. Does @Controller always return an HTML page?**

No. It can return a view, JSON, text, or other response data. For response data, use `@ResponseBody`.

**Q4. What happens if we return a String from @RestController?**

The string is written directly into the HTTP response body instead of being treated as a view name.

**Q5. What is the role of DispatcherServlet?**

It is the Front Controller in Spring MVC. It receives incoming HTTP requests and delegates them to the appropriate handler.

---

## Quick Interview Revision

- `@Controller` → Spring MVC → ViewResolver → View.
- `@RestController` → Spring MVC → HttpMessageConverter → Response Body.
- `@RestController = @Controller + @ResponseBody`.