What is oops
Its a programming pradigm which deals with the objects that cotain data(fields) and behaviour(methods).

what are 4 constructor in java
Default Constructor: A constructor that does not accept any parameters and initializes an object with default values.
Parameterized Constructor: A constructor that accepts parameters to initialize an object with specific values.
Copy Constructor: A user-defined constructor that creates a new object by copying the data of another object of the same class.
Private Constructor: A constructor declared with the private access modifier that prevents object creation from outside the class.

What are the 4 pillars of OOPs? Explain each with real example.					

What is encapsulation and How did you implement it in your project

Encapsulation means bundling data and behavior into a class, keeping fields private, and only allowing changes through validated methods — so an object can never be pushed into an invalid state from outside. In my RCUServiceImpl, before updating rcuStatus, I check whether the case is assigned, and whether it's already APPROVED or REJECTED — if so, I block the update. Only a PENDING case can move to APPROVED or REJECTED. That's the invariant encapsulation protects here.
, since the entity uses Lombok's @Data, the setters are technically public, so the actual protection is a service-layer convention rather than a hard class-level guarantee — which is a common trade-off when you're optimizing for less boilerplate."

# Four Pillars of OOPs

1. **Encapsulation:** Wrapping data and methods into a single unit (class) and restricting direct access using access modifiers.
    - Example: Private variables with public getters and setters.

2. **Inheritance:** One class acquires the properties and methods of another class using `extends`.
    - Example: `class Dog extends Animal`.

3. **Polymorphism:** One method or interface can have different implementations.
    - **Compile-time:** Method overloading.
    - **Runtime:** Method overriding.

4. **Abstraction:** Hiding implementation details and exposing only essential functionality.
    - Achieved using abstract classes and interfaces.

---

# Abstract Class vs Interface

| Abstract Class | Interface |
|---|---|
| Declared using `abstract class` | Declared using `interface` |
| Can have abstract and concrete methods | Can have abstract, default, static, and private methods |
| Can have instance variables | Variables are implicitly `public static final` |
| Can have constructors | Cannot have constructors |
| Supports single class inheritance | A class can implement multiple interfaces |
| Can have different access modifiers | Abstract methods are implicitly `public` |
| Extended using `extends` | Implemented using `implements` |

## Abstract Class Example

```java
abstract class Animal {
    abstract void sound();

    void eat() {
        System.out.println("Eating...");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Barking");
    }
}
```

## Interface Example

```java
interface Payment {
    void pay();

    default void message() {
        System.out.println("Payment processing...");
    }
}

class UpiPayment implements Payment {
    @Override
    public void pay() {
        System.out.println("Paid using UPI");
    }
}
```

## When to Use?

- **Abstract class:** When related classes share common state and behaviour.
- **Interface:** When you want to define a contract that different classes can implement.

**Interview Tip:** A class can extend only one class but can implement multiple interfaces.