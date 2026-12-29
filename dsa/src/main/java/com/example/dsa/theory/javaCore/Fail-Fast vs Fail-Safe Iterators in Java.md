# Fail-Fast vs Fail-Safe Iterators in Java

31 May 2025

| Aspect | Fail-Fast Iterators | Fail-Safe Iterators |
|---|---|---|
| Modification Handling | Does not allow modification of a collection during iteration. | Allows modification of a collection during iteration. |
| Exception Behavior | Throws `ConcurrentModificationException` if the collection is modified while iterating. | No exception is thrown — safe to modify while iterating. |
| How It Works | Uses the original collection to traverse elements. | Uses a copy of the original collection to traverse elements. |
| Memory Usage | No extra memory needed — no duplication involved. | Requires extra memory to clone the collection. |
| Examples | Iterators returned by `ArrayList`, `Vector`, and `HashMap`. | Iterators returned by `ConcurrentHashMap`. |


# Fail-Fast vs Fail-Safe Iterators

### Fail-Fast Iterator
A fail-fast iterator throws `ConcurrentModificationException` if a collection is structurally modified while iterating, except through the iterator's own supported modification methods.

### Fail-Safe Iterator
An informal term for iterators that tolerate concurrent modifications without throwing `ConcurrentModificationException`. Examples include snapshot-based and weakly consistent iterators.

### CopyOnWriteArrayList (Snapshot-Based Iterator)

1. When an iterator is created, it captures a snapshot of the current array.
2. When we modify the list, Java creates a new array containing the updated elements.
3. The existing iterator continues reading the old snapshot.
4. The original list now references the new array.
5. Changes are retained in the original list but are not visible to the existing iterator.

### ConcurrentHashMap (Weakly Consistent Iterator)

1. It does not create a complete snapshot of the map.
2. Modifications directly update the map's internal data structure.
3. Its iterator continues iterating without throwing `ConcurrentModificationException`.
4. It may reflect modifications made during iteration, but there is no guarantee that all such changes will be visible.
5. Changes are retained in the original map.

### Difference Between Both

| Feature | CopyOnWriteArrayList | ConcurrentHashMap |
|---|---|---|
| Iterator type | Snapshot-based | Weakly consistent |
| Creates snapshot | Yes | No |
| Concurrent modifications | Creates a new array | Updates map internally |
| Existing iterator sees changes | No | May see changes |
| Throws ConcurrentModificationException | No | No |
| Changes retained in original collection | Yes | Yes |