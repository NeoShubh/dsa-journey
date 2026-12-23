# Spring Boot – Dependency Injection, Bean Scopes and Lifecycle

## 1. Dependency Injection (DI)

Dependency Injection is a design pattern where Spring creates the required objects (dependencies) and injects them into another object instead of the class creating them itself.

### Without Dependency Injection

```java
@Service
class LoanService {
    private LoanRepository repository = new LoanRepository();
}
```

Here, LoanService is responsible for creating its own dependency. This creates tight coupling.

### With Dependency Injection

```java
@Service
class LoanService {

    private final LoanRepository repository;

    public LoanService(LoanRepository repository) {
        this.repository = repository;
    }
}
```

Spring creates the LoanRepository bean and injects it into LoanService.

### How does Spring know which objects to create?

Spring uses the **IoC Container (Inversion of Control Container)**.

Think of it as a container that:
- Finds classes that Spring should manage.
- Creates their objects.
- Stores those objects (called Beans).
- Injects dependencies wherever required.

### How does it work?

1. When we use `@SpringBootApplication`, it includes `@ComponentScan`.
2. Spring scans the base package containing the main application class and its subpackages.
3. It identifies classes annotated with `@Component`, `@Service`, `@Repository`, etc.
4. Spring creates and registers their beans inside the IoC container.
5. When LoanService requires LoanRepository, Spring finds the matching bean and injects it through the constructor.

### Important Terms

- **IoC:** Spring controls object creation instead of our application code.
- **DI:** Spring supplies the required dependencies.
- **Bean:** An object managed by Spring.

### Constructor Injection

```java
@Service
public class LoanService {

    private final LoanRepository repository;

    public LoanService(LoanRepository repository) {
        this.repository = repository;
    }
}
```

**Why constructor injection?**
- Makes dependencies mandatory.
- Supports immutability using `final`.
- Easier to write unit tests.
- Avoids tight coupling to object creation.

---

## 2. Bean Scopes

Bean scope defines how many instances of a bean Spring creates and how long they live.

### Singleton Scope

- Spring creates one object per IoC container and bean definition.
- Every time the bean is requested, Spring provides the same object.
- This is the default scope.

```java
@Service
public class LoanService {
}
```

### Prototype Scope

- Spring creates a new object every time the bean is requested from the container.
- Each lookup gets a separate instance.

```java
@Service
@Scope("prototype")
public class LoanService {
}
```

For example, if we request the bean three times from the Spring application context, Spring creates three objects.

### Other Bean Scopes

| Scope | Meaning |
|---|---|
| Singleton | One instance per container |
| Prototype | New instance per container lookup |
| Request | One instance per HTTP request |
| Session | One instance per HTTP session |
| Application | One instance per ServletContext |
| WebSocket | One instance per WebSocket session |

### Singleton vs Prototype

| Singleton | Prototype |
|---|---|
| One instance per container | New instance per lookup |
| Default scope | Explicitly configured |
| Commonly used for services and repositories | Used when independent object instances are needed |

### Is Singleton Thread-Safe?

Singleton does not automatically mean thread-safe.

Imagine 100 users accessing the same LoanService object simultaneously.

```java
@Service
public class LoanService {

    private Long loanId;

    public void processLoan(Long id) {
        this.loanId = id;

        // Process loan
    }
}
```

What can go wrong?

1. User A calls `processLoan(101)`.
2. loanId becomes 101.
3. User B calls `processLoan(202)`.
4. loanId becomes 202.
5. User A might accidentally process loan 202!

This is called a **Race Condition**.

### How to avoid it?

Keep request-specific data in local variables rather than shared instance variables.

```java
@Service
public class LoanService {

    public void processLoan(Long id) {
        Long loanId = id;

        // Process loan
    }
}
```

Local variables belong to individual method executions, so concurrent calls don't share them.

**Remember:**
- Singleton beans are shared across requests.
- Spring does not automatically make them thread-safe.
- Avoid mutable shared instance variables in service classes.
- Local variables are generally safe from this kind of interference.

**Important:** Injecting a prototype bean directly into a singleton bean does not automatically create a new prototype instance on every method call. For that, we can use `ObjectProvider`.

---

## 3. Bean Lifecycle

Bean lifecycle means the different stages a Spring bean goes through, from its creation until its destruction.

### Basic Lifecycle

1. Bean Instantiation – Spring creates the object.
2. Dependency Injection – Spring injects the required dependencies.
3. Initialization – Spring performs initialization callbacks.
4. Bean Ready to Use – The bean is available for normal use.
5. Destruction – Spring invokes the destruction callback when the container shuts down.

### @PostConstruct

`@PostConstruct` executes after dependency injection is completed and before the bean is made available for normal use.

```java
@Service
public class LoanService {

    private final LoanRepository repository;

    public LoanService(LoanRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    public void init() {
        System.out.println("LoanService initialized");
    }
}
```

**Execution order:**

1. Spring creates LoanService.
2. Spring injects LoanRepository.
3. `@PostConstruct` executes.
4. LoanService becomes ready for normal use.

### @PreDestroy

`@PreDestroy` executes before a managed bean is destroyed.

```java
@PreDestroy
public void cleanup() {
    System.out.println("LoanService destroyed");
}
```

It can be used for cleanup operations.

**Important:** `@PreDestroy` is generally called for singleton beans when the Spring context closes. Spring does not manage destruction callbacks for prototype beans.

### Constructor vs @PostConstruct

| Constructor | @PostConstruct |
|---|---|
| Executes during object creation | Executes after dependency injection |
| Used to initialize required dependencies | Used for initialization logic requiring injected dependencies |

**Interview Answer:**

"The constructor is executed during object creation, whereas @PostConstruct executes after dependency injection is completed. We use @PostConstruct when initialization logic depends on injected beans."

---

## 4. BeanPostProcessor

BeanPostProcessor is an extension point that allows Spring to execute custom logic before and after a bean is initialized.

It has two important methods:

```java
public interface BeanPostProcessor {

    Object postProcessBeforeInitialization(
        Object bean, String beanName);

    Object postProcessAfterInitialization(
        Object bean, String beanName);
}
```

### Example

Suppose we want to log every bean that Spring initializes.

```java
@Component
public class MyBeanProcessor implements BeanPostProcessor {

    @Override
    public Object postProcessBeforeInitialization(
            Object bean, String beanName) {

        System.out.println("Before: " + beanName);
        return bean;
    }

    @Override
    public Object postProcessAfterInitialization(
            Object bean, String beanName) {

        System.out.println("After: " + beanName);
        return bean;
    }
}
```

Spring automatically detects this processor and applies it to beans.

### Execution Order

1. Constructor executes.
2. Dependencies are injected.
3. `postProcessBeforeInitialization()` executes.
4. `@PostConstruct` executes.
5. `postProcessAfterInitialization()` executes.
6. Bean is ready for use.

### Important Interview Point

Spring also uses BeanPostProcessor internally to implement features such as `@Autowired` processing and proxy-based mechanisms.

### Difference Between Lifecycle Mechanisms

| Mechanism | Purpose |
|---|---|
| Constructor | Creates object |
| Dependency Injection | Injects dependencies |
| BeanPostProcessor | Executes logic before/after initialization |
| @PostConstruct | Performs initialization |
| @PreDestroy | Performs cleanup |

---

## 5. @Component Annotation

`@Component` tells Spring to manage a class as a bean.

```java
@Component
public class LoanValidator {

    public boolean validate() {
        return true;
    }
}
```

What happens?

1. Spring scans the class.
2. Finds `@Component`.
3. Creates its object.
4. Registers it as a Spring bean in the IoC container.

We can inject it into another class:

```java
@Service
public class LoanService {

    private final LoanValidator validator;

    public LoanService(LoanValidator validator) {
        this.validator = validator;
    }
}
```

**Remember:** `@Component` tells Spring to manage this class automatically through component scanning.

Other annotations such as `@Service`, `@Repository` and `@Controller` are specialized forms of `@Component`.

---

## 6. @Bean Annotation

`@Bean` is used to manually register an object inside the Spring IoC container.

Imagine you want to use a third-party library such as Jackson's ObjectMapper.

You cannot modify that library's source code to add `@Component`.

So you use `@Bean`.

```java
@Configuration
public class AppConfig {

    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper();
    }
}
```

What happens?

1. Spring finds the `@Configuration` class.
2. Executes the `@Bean` method.
3. Takes the returned object.
4. Registers it in the IoC container.

You can now inject ObjectMapper anywhere.

```java
@Service
public class LoanService {

    private final ObjectMapper objectMapper;

    public LoanService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }
}
```

### Difference Between @Component and @Bean

| @Component | @Bean |
|---|---|
| Applied to a class | Applied to a method |
| Automatic component scanning | Explicit bean declaration |
| Generally used for our own classes | Useful for third-party classes and custom configuration |

**Easy way to remember:**

- `@Component`: Spring, please create and manage this class.
- `@Bean`: Spring, please manage the object returned by this method.

---

## 7. @Primary Annotation

Suppose we have two payment implementations:

```java
@Component
public class UpiPayment implements PaymentService {
}

@Component
public class CardPayment implements PaymentService {
}
```

And our service:

```java
@Service
public class LoanService {

    private final PaymentService paymentService;

    public LoanService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }
}
```

What happens?

Spring finds two beans of type PaymentService:

- UpiPayment
- CardPayment

Spring doesn't know which one to inject.

It throws `NoUniqueBeanDefinitionException`.

### Solution: @Primary

```java
@Component
@Primary
public class UpiPayment implements PaymentService {
}
```

Now Spring prefers UpiPayment whenever it needs a PaymentService, unless a more specific qualifier is provided.

---

## 8. @Qualifier Annotation

What if we specifically want CardPayment?

We use `@Qualifier`.

```java
@Service
public class LoanService {

    private final PaymentService paymentService;

    public LoanService(
        @Qualifier("cardPayment") PaymentService paymentService
    ) {
        this.paymentService = paymentService;
    }
}
```

Now Spring injects CardPayment even though UpiPayment is marked as `@Primary`.

By default, Spring uses the class name with its first letter lowercase as the bean name.

### Difference Between @Primary and @Qualifier

| @Primary | @Qualifier |
|---|---|
| Defines the preferred bean | Explicitly selects a bean |
| Applied to bean definition | Applied at injection point (or bean definition) |
| Used as default preference | Used for a specific dependency |

**Remember:**
- `@Primary` → Preferred bean by default.
- `@Qualifier` → Explicitly select a particular bean.

---

## 9. Quick Interview Revision

| Question | Short Answer |
|---|---|
| What is DI? | Spring injects required dependencies instead of the class creating them. |
| What is IoC? | Spring controls object creation and dependency management. |
| What is a Bean? | An object managed by Spring. |
| What is the default bean scope? | Singleton. |
| Does Singleton mean thread-safe? | No. |
| What is Prototype scope? | A new object is created on every container lookup. |
| What does @PostConstruct do? | Executes after dependency injection. |
| What does @PreDestroy do? | Executes before bean destruction. |
| What is BeanPostProcessor? | Allows custom logic before and after initialization. |
| What does @Component do? | Makes a class eligible for component scanning. |
| What does @Bean do? | Registers an object returned by a method. |
| What does @Primary do? | Marks the preferred bean. |
| What does @Qualifier do? | Selects a specific bean for injection. |