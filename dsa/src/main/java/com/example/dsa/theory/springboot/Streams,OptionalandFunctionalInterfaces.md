

# Java 8 – Streams, Optional and Functional Interfaces

## 1. Java Streams

Streams help process collections of data in a declarative way without manually writing loops.

### Example

```java
List<Integer> numbers = List.of(1, 2, 3, 4, 5);

List<Integer> result = numbers.stream()
        .filter(n -> n % 2 == 0)
        .map(n -> n * n)
        .toList();

System.out.println(result); // [4, 16]
```

Here:
- `stream()` creates a stream.
- `filter()` selects even numbers.
- `map()` transforms each number.
- `toList()` collects the result.

### map() vs flatMap()

**map():** Transforms each element into another element. One input produces one output.

```java
List<String> names = List.of("Shubham", "Rahul");

List<Integer> lengths = names.stream()
        .map(String::length)
        .toList();

// [7, 5]
```

**flatMap():** Transforms each element into a stream and then flattens all streams into one stream.

```java
List<List<Integer>> numbers = List.of(
        List.of(1, 2),
        List.of(3, 4)
);

List<Integer> result = numbers.stream()
        .flatMap(List::stream)
        .toList();

// [1, 2, 3, 4]
```

**Interview answer:** `map()` transforms each element, whereas `flatMap()` transforms and flattens nested streams into a single stream.

---

## 2. Optional

`Optional` is a container that may or may not contain a value. It helps avoid directly dealing with null values and reduces accidental `NullPointerException`.

### Example

```java
Optional<String> name = Optional.ofNullable(null);

System.out.println(name.orElse("Unknown"));
```

Output:

```text
Unknown
```

### Important methods

| Method | Purpose |
|---|---|
| `of()` | Creates Optional with a non-null value |
| `ofNullable()` | Allows a nullable value |
| `isPresent()` | Checks whether a value exists |
| `orElse()` | Returns default value if empty |
| `orElseGet()` | Lazily executes supplier if empty |
| `orElseThrow()` | Throws exception if empty |
| `ifPresent()` | Executes action if value exists |
| `map()` | Transforms the contained value |
| `flatMap()` | Transforms into another Optional without nesting |

### orElse() vs orElseGet()

```java
optional.orElse(getDefaultValue());
```

`getDefaultValue()` executes even if the Optional has a value.

```java
optional.orElseGet(() -> getDefaultValue());
```

The supplier executes only when the Optional is empty.

---

## 3. Functional Interfaces

A functional interface is an interface that contains exactly one abstract method (SAM).

It can have multiple default and static methods.

Java 8 introduced lambda expressions, making functional interfaces easier to implement.

### Common functional interfaces

| Interface | Method | Purpose |
|---|---|---|
| Predicate | `test()` | Takes input, returns boolean |
| Function | `apply()` | Takes input, returns output |
| Consumer | `accept()` | Takes input, returns nothing |
| Supplier | `get()` | Takes no input, returns output |

### Examples

```java
// Predicate
Predicate<Integer> isEven = n -> n % 2 == 0;

// Function
Function<Integer, Integer> square = n -> n * n;

// Consumer
Consumer<String> print = s -> System.out.println(s);

// Supplier
Supplier<String> message = () -> "Hello Java";
```

### Real project example

Imagine validating loan applications:

```java
Predicate<Loan> isApproved =
        loan -> loan.getStatus().equals("APPROVED");

Function<Loan, String> getLoanId =
        loan -> loan.getLoanId().toString();

Consumer<Loan> logLoan =
        loan -> System.out.println(loan.getStatus());
```

---

## Quick Interview Revision

1. **Streams:** Process collections declaratively using operations like `filter()`, `map()` and `collect()`.
2. **map():** Transforms each element into another element.
3. **flatMap():** Transforms and flattens nested streams into a single stream.
4. **Optional:** Container that may or may not contain a value; helps handle null safely.
5. **Functional Interface:** Interface with exactly one abstract method.
6. **Predicate:** Takes input and returns boolean.
7. **Function:** Takes input and returns output.
8. **Consumer:** Takes input and returns nothing.
9. **Supplier:** Takes no input and returns output.

