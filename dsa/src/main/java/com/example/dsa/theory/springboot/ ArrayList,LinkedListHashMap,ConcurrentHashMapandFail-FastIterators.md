

# Java Collections – ArrayList, LinkedList, HashMap, ConcurrentHashMap and Fail-Fast Iterators

## 1. ArrayList vs LinkedList

Both implement the `List` interface, but their internal data structures are different.

### ArrayList

Uses a **dynamic array** internally.

```java
List<String> names = new ArrayList<>();

names.add("Shubham");
names.add("Rahul");
names.add("Amit");

System.out.println(names.get(1)); // Rahul
```

- Fast random access using index: O(1).
- Adding at the end: O(1) amortized.
- Inserting or deleting in the middle: O(n), because elements need shifting.
- Uses less memory per element compared to LinkedList.

### LinkedList

Uses a **doubly linked list** internally.

Each node stores:
- Data
- Reference to the previous node.
- Reference to the next node.

- Access by index: O(n), because it traverses nodes.
- Adding or removing at the beginning/end: O(1).
- Inserting or deleting at a known node: O(1).
- More memory overhead due to node references.

### Comparison

| Operation | ArrayList | LinkedList |
|---|---|---|
| Get by index | O(1) | O(n) |
| Add at end | O(1)* | O(1) |
| Add at beginning | O(n) | O(1) |
| Remove at beginning | O(n) | O(1) |
| Search | O(n) | O(n) |

*Amortized complexity.*

**Interview takeaway:** ArrayList is generally preferred because it provides fast access and better cache locality. LinkedList is useful when frequently adding/removing at the ends, but it is not automatically faster for middle insertions because locating the node takes O(n).

---

## 2. HashMap vs ConcurrentHashMap

Both store data as key-value pairs, but the main difference is **thread safety**.

### HashMap

```java
Map<Integer, String> map = new HashMap<>();

map.put(1, "Shubham");
map.put(2, "Rahul");
```

- Not thread-safe.
- Multiple threads modifying it concurrently can cause race conditions and inconsistent results.
- Allows one null key and multiple null values.
- Generally faster in single-threaded scenarios.

### ConcurrentHashMap

```java
Map<Integer, String> map = new ConcurrentHashMap<>();

map.put(1, "Shubham");
map.put(2, "Rahul");
```

- Thread-safe for concurrent operations.
- Uses fine-grained synchronization and CAS rather than locking the entire map for every update.
- Does not allow null keys or null values.
- Designed for concurrent access.

### Internal working

In Java 8+, ConcurrentHashMap uses:

- **CAS (Compare-And-Swap):** Used for certain updates without traditional locking.
- **Bucket-level synchronization:** Synchronizes on individual buckets when needed.
- Multiple threads can work on different buckets concurrently.

**Project example:** Imagine multiple loan-processing threads updating loan statuses simultaneously. ConcurrentHashMap is safer when they share a map.

### Comparison

| Feature | HashMap | ConcurrentHashMap |
|---|---|---|
| Thread-safe | No | Yes |
| Null key | One | Not allowed |
| Null values | Allowed | Not allowed |
| Concurrent updates | Unsafe | Supported |
| Locking | No synchronization | Fine-grained synchronization |

---

## 3. Fail-Fast Iterators

A fail-fast iterator detects structural modifications to a collection while iterating, when those modifications happen outside the iterator's own supported methods.

### Example

```java
List<String> names = new ArrayList<>();

names.add("Shubham");
names.add("Rahul");
names.add("Amit");

for (String name : names) {
    if (name.equals("Rahul")) {
        names.remove(name);
    }
}
```

This can throw:

```text
ConcurrentModificationException
```

### Why does this happen?

ArrayList maintains an internal modification count called `modCount`.

1. When the collection is structurally modified, `modCount` changes.
2. The iterator maintains an expected modification count.
3. The iterator checks whether both counts match.
4. If they don't match, it may throw `ConcurrentModificationException`.

### How to fix it?

**Option 1: Use Iterator.remove()**

```java
Iterator<String> iterator = names.iterator();

while (iterator.hasNext()) {
    if (iterator.next().equals("Rahul")) {
        iterator.remove();
    }
}
```

**Option 2: Use removeIf()**

```java
names.removeIf(name -> name.equals("Rahul"));
```

### Fail-Fast vs Weakly Consistent Iterators

| Fail-fast | Weakly consistent |
|---|---|
| Detects unexpected structural modifications | Designed to support concurrent modifications |
| May throw ConcurrentModificationException | Does not throw it for concurrent modifications |
| Example: ArrayList iterator | Example: ConcurrentHashMap iterator |
| Example: HashMap iterator | Example: ConcurrentHashMap iterator |

Note: Fail-fast is best-effort, not a guaranteed thread-safety mechanism. ConcurrentHashMap iterators are weakly consistent, not snapshots.

---

## Quick Interview Revision

1. **ArrayList vs LinkedList:** ArrayList uses a dynamic array; LinkedList uses a doubly linked list.
2. **HashMap vs ConcurrentHashMap:** HashMap is not thread-safe; ConcurrentHashMap supports concurrent access.
3. **Fail-fast iterator:** Detects unexpected structural modifications and may throw ConcurrentModificationException.
4. **Safe removal during iteration:** Use `Iterator.remove()` or `removeIf()`.

