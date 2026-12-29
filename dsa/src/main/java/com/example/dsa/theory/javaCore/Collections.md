# ArrayList vs LinkedList

Both ArrayList and LinkedList implement the List interface in Java.

| ArrayList | LinkedList |
|---|---|
| Uses a dynamic array internally. | Uses a doubly linked list internally. |
| Fast random access using index: O(1). | Random access takes O(n). |
| Insertion and deletion in the middle take O(n). | Insertion and deletion are O(1) when the node position is already known; finding the position takes O(n). |
| Adding an element at the end is amortized O(1). | Adding an element at the end is O(1). |
| Uses less memory per element. | Uses more memory because each node stores previous and next references. |
| Better for frequent read operations. | Useful for frequent insertions and deletions when the position is already known. |

## Internal Working of ArrayList

- Internally uses an array to store elements.
- Initially creates an array with a default capacity of 10 when using the no-argument constructor.
- When the array becomes full, it creates a larger array and copies the existing elements.
- Inserting an element in the middle requires shifting elements to the right.
- Removing an element requires shifting subsequent elements to the left.

## Internal Working of LinkedList

- Internally uses a doubly linked list.
- Each node contains three things:
    - Previous node reference.
    - Data.
    - Next node reference.
- Insertion and deletion involve updating node references.
- It does not require shifting elements like ArrayList.

---

# Internal Working of HashMap

HashMap stores data in key-value pairs.

```java
HashMap<String, Integer> map = new HashMap<>();

map.put("Java", 100);
map.put("Python", 200);
```

## 1. Internal Structure

- HashMap internally uses an array of buckets.
- Each bucket can contain nodes storing key, value, hash and next reference.
- Multiple entries can be stored in the same bucket using a linked list or a balanced tree.

## 2. How put() Works

When we insert a key-value pair:

1. HashMap calls the key's `hashCode()` method.
2. It calculates the hash using the hash spreading function.
3. It calculates the bucket index using:

```java
index = (n - 1) & hash;
```

4. If the bucket is empty, it inserts the new node.
5. If the bucket already contains an entry:
    - It compares the hash and key using `equals()`.
    - If the key already exists, it updates the value.
    - Otherwise, it adds a new node to that bucket.

## 3. How get() Works

1. Calls the key's `hashCode()` method.
2. Calculates the bucket index.
3. Checks the bucket for the matching key.
4. Uses `equals()` to identify the correct key.
5. Returns the corresponding value.

## 4. Collision Handling

A collision occurs when multiple keys map to the same bucket.

HashMap handles collisions using:

- **Linked List:** Multiple nodes are stored in the same bucket.
- **Red-Black Tree:** When a bucket becomes sufficiently large (treeification threshold is 8), it can be converted into a balanced tree if the table capacity is at least 64.

## 5. Important Points

- Default initial capacity: 16.
- Default load factor: 0.75.
- When the size exceeds the threshold (capacity × load factor), HashMap resizes.
- Average time complexity of `put()` and `get()`: O(1).
- Worst-case complexity: O(n) in general, while treeified buckets provide O(log n) lookup under suitable conditions.
- HashMap allows one null key and multiple null values.
- HashMap is not thread-safe.

---

# HashMap vs ConcurrentHashMap

| HashMap | ConcurrentHashMap |
|---|---|
| Not thread-safe. | Thread-safe for concurrent operations. |
| Allows one null key and multiple null values. | Does not allow null keys or null values. |
| Suitable for single-threaded operations. | Suitable for concurrent access by multiple threads. |
| No built-in concurrency control. | Uses CAS and synchronized locking for updates when needed. |
| Iterators are fail-fast. | Iterators are weakly consistent. |
| Can have concurrent modification issues when shared between threads. | Designed to support concurrent reads and updates safely. |

## Internal Working of ConcurrentHashMap

- ConcurrentHashMap allows multiple threads to access the map safely.
- Reads generally do not require locking.
- Updates use CAS (Compare-And-Swap) and synchronized locking on individual buckets when needed.
- It does not lock the entire map for every update.
- It uses the same basic bucket-based structure, with linked lists and tree bins for collisions.

## Why ConcurrentHashMap Instead of Hashtable?

- Hashtable synchronizes its methods, which can restrict concurrent access.
- ConcurrentHashMap provides better concurrency by allowing multiple threads to work on different buckets.
- It is generally more suitable for concurrent applications.

**Interview Tip:** HashMap is not thread-safe, whereas ConcurrentHashMap is designed for thread-safe concurrent access without locking the entire map for every operation.