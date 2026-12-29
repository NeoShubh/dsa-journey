# JVM Basics and Garbage Collection in Java

## 1. What is JVM?

JVM (Java Virtual Machine) executes Java bytecode and makes Java platform-independent.

**Execution flow:**

`.java` → Compiler (`javac`) → `.class` bytecode → JVM → Execution

## 2. JVM vs JRE vs JDK

- **JVM:** Executes Java bytecode.
- **JRE:** Provides the JVM and libraries needed to run Java applications.
- **JDK:** Provides tools needed to develop Java applications, including the compiler.

## 3. JVM Memory Areas

- **Heap:** Stores objects and arrays; shared across threads.
- **Stack:** Stores method calls, local variables, and references; each thread has its own stack.
- **Metaspace:** Stores class metadata in native memory.
- **PC Register:** Tracks the current JVM instruction for each thread.
- **Native Method Stack:** Supports native method execution.

**Example:**

```java
Employee emp = new Employee();
```

The `emp` reference is a local variable in the stack frame, while the `Employee` object is generally allocated on the heap.

## 4. What is Garbage Collection (GC)?

Garbage Collection automatically reclaims heap memory occupied by objects that are no longer reachable by the application.

```java
Employee emp = new Employee();
emp = null;
```

If no other reachable reference points to the object, it becomes eligible for garbage collection. It is not necessarily removed immediately.

### 5. How does Garbage Collection work?

Java uses GC to identify and remove objects that are no longer reachable.

**GC Roots include:**

- Local variables holding references in active stack frames.
- Static references.
- Active threads.
- JNI references.

**The basic process:**

1. GC starts from GC Roots.
2. It traverses references from those roots.
3. Objects that can be reached are considered live.
4. Objects that cannot be reached are eligible for garbage collection.
5. GC reclaims their memory.

**Example:**

```java
public class Main {
    public static void main(String[] args) {
        Employee emp = new Employee();

        emp = null;
    }
}
```

**What happens here?**

1. Initially, `emp` references an `Employee` object in the heap.
2. When we assign `null`, the reference is removed.
3. If no other references point to that object, it becomes unreachable.
4. GC can reclaim its memory.

### 6. What is a Memory Leak in Java?

This is where things get interesting.

A memory leak happens when objects are no longer needed by the application but are still reachable through references.

**Example:**

```java
static List<Employee> employees = new ArrayList<>();

public void addEmployee() {
    Employee emp = new Employee();
    employees.add(emp);
}
```

If we continuously add employees but never remove them, the static list keeps references to those objects.

GC cannot collect them because they are still reachable.

### 7. Generational GC

- **Young Generation:** Contains newly allocated objects. Many become unreachable quickly.
- **Old Generation:** Contains objects that survive long enough to be promoted.

Common collectors include Serial GC, Parallel GC, G1 GC, and ZGC. They differ in throughput, resource usage, and pause-time goals.

### 8. Important Points

- `System.gc()` requests garbage collection but does not guarantee it.
- Java memory leaks can occur when unused objects remain reachable, such as through a static collection.
- Setting a reference to `null` does not immediately delete an object.
- `OutOfMemoryError` can occur when the JVM cannot allocate required memory.

## Interview Answer

"The JVM executes Java bytecode and manages runtime memory. Its main memory areas include the heap for objects, the stack for method execution, and Metaspace for class metadata. Garbage collection automatically reclaims heap memory occupied by unreachable objects. However, the JVM decides when garbage collection runs, so objects are not removed immediately when their references are set to null."