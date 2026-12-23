
# Application Scaling – Replicas, Caching, Indexing and Connection Pool

Scaling means increasing an application's capacity to handle more users and requests without degrading performance.

## 1. Replicas (Horizontal Scaling)

A replica is another running instance of the same service.

Suppose Loan Service runs on port 4002. If traffic increases, we can run multiple instances.

**Types of Scaling:**

- **Horizontal Scaling:** Add more instances of the same application.
- **Vertical Scaling:** Increase CPU and RAM of an existing instance.

**How it works:**

- All replicas run the same application.
- A load balancer distributes incoming requests.
- If one instance fails, other healthy instances can continue handling requests.

**Benefits:**
- Handles more traffic.
- Improves availability.
- Distributes workload across instances.

## 2. Caching

Caching stores frequently accessed data in faster storage so we don't repeatedly query the database.

Example: In a Loan Processing Platform, frequently accessed loan status or customer details can be cached in Redis.

**How it works:**

1. Application checks Redis first.
2. If data exists, it returns the cached data (Cache Hit).
3. If data doesn't exist, it fetches data from the database (Cache Miss).
4. The fetched data can be stored in Redis for future requests.

### Spring Boot Cache Annotations

- `@Cacheable` – Checks the cache first and stores the result if not present.
- `@CachePut` – Updates the cache with the method result.
- `@CacheEvict` – Removes data from the cache.

**Important:** When loan status changes, the cached status must be updated or invalidated. Otherwise, users might see stale data.

**Benefits:**
- Reduces repeated database queries.
- Improves response time.
- Reduces database load.

## 3. Database Indexing

An index helps the database find records faster without scanning the entire table.

Example: If we have 1 million loan records and frequently search using `loan_id`, an index can improve query performance.

```sql
CREATE INDEX idx_loan_id
ON loans(loan_id);
```

Another example:

```sql
CREATE INDEX idx_loan_status
ON loans(application_status);
```

**Benefits:**
- Faster SELECT queries.
- Faster filtering and searching.
- Can improve JOIN performance when appropriate columns are indexed.

**Trade-offs:**
- Requires additional storage.
- INSERT, UPDATE and DELETE operations can become slower because indexes also need maintenance.
- Too many indexes can hurt performance.

## 4. Database Connection Pool

Opening a new database connection for every request is expensive.

A connection pool maintains a collection of reusable database connections.

Spring Boot commonly uses **HikariCP** as its default connection pool.

### How it works

1. Application requests a database connection.
2. HikariCP provides an available connection.
3. Application executes the database query.
4. Connection is returned to the pool for reuse.

### Configuration Example

```properties
spring.datasource.hikari.maximum-pool-size=10
spring.datasource.hikari.minimum-idle=5
spring.datasource.hikari.connection-timeout=30000
```

### Important Properties

- `maximum-pool-size`: Maximum number of connections.
- `minimum-idle`: Minimum number of idle connections maintained.
- `connection-timeout`: Maximum time to wait for an available connection.

**Benefits:**
- Reuses database connections.
- Avoids repeatedly creating new connections.
- Improves database access efficiency.

## 5. Quick Revision

| Concept | Purpose |
|---|---|
| Replicas | Handle more traffic using multiple instances |
| Horizontal Scaling | Add more application instances |
| Vertical Scaling | Increase CPU and RAM |
| Caching | Reduce repeated database queries |
| Indexing | Find database records faster |
| Connection Pool | Reuse database connections efficiently |
| HikariCP | Default Spring Boot connection pool implementation |

## 6. Interview Answer

"To improve application scalability, I use horizontal scaling by running multiple service instances behind a load balancer. I use Redis caching to reduce repeated database queries, database indexing to improve query performance, and HikariCP connection pooling to reuse database connections efficiently."
