
# JPA – Lazy vs Eager Fetching, N+1 Problem and Fixes

## 1. Lazy vs Eager Fetching

In JPA, fetching defines **when related data is loaded from the database**.

Example: A `Loan` entity has a relationship with a `Customer` entity.

### Lazy Fetching (`FetchType.LAZY`)

- Loads the loan first.
- Loads the customer only when we access `loan.getCustomer()`.
- Avoids loading unnecessary data.

```java
@ManyToOne(fetch = FetchType.LAZY)
private Customer customer;
```

### Eager Fetching (`FetchType.EAGER`)

- Loads the customer along with the loan.
- Fetches related data even if we don't access it.

```java
@ManyToOne(fetch = FetchType.EAGER)
private Customer customer;
```

### Default Fetching Strategies

| Relationship | Default |
|---|---|
| `@OneToMany` | LAZY |
| `@ManyToMany` | LAZY |
| `@ManyToOne` | EAGER |
| `@OneToOne` | EAGER |

**Best practice:** Prefer LAZY fetching for associations and explicitly fetch the data required by a particular use case.

## 2. N+1 Problem

The N+1 problem occurs when JPA executes:

- 1 query to fetch the main entities.
- N additional queries to fetch related entities individually.

### Example

Suppose we fetch 100 loans, and each loan has a customer.

```java
List<Loan> loans = loanRepository.findAll();

for (Loan loan : loans) {
    System.out.println(loan.getCustomer().getName());
}
```

This can execute:

- 1 query to fetch all loans.
- 100 additional queries to fetch each customer's details.

**Total: 101 queries.**

This is called the N+1 problem.

## 3. Fixes for N+1

### A. JOIN FETCH

Fetches the loan and its customer together using a join.

```java
@Query("SELECT l FROM Loan l JOIN FETCH l.customer")
List<Loan> findAllLoansWithCustomers();
```

Instead of executing multiple queries, JPA can fetch both entities using one SQL query.

### B. EntityGraph

Allows us to specify which relationships should be fetched eagerly for a particular repository method.

```java
@EntityGraph(attributePaths = {"customer"})
List<Loan> findAll();
```

### C. Batch Fetching

Loads related entities in batches instead of executing one query for every entity.

```java
@BatchSize(size = 20)
@ManyToOne(fetch = FetchType.LAZY)
private Customer customer;
```

For 100 customers, this can reduce the number of additional queries significantly.

### D. DTO Projection

Fetches only the required fields instead of loading complete entities.

```java
@Query("""
    SELECT new com.example.dto.LoanDTO(
        l.id, l.amount, c.name
    )
    FROM Loan l
    JOIN l.customer c
""")
List<LoanDTO> findLoanDetails();
```

## 4. Why Not Make Everything EAGER?

Making every relationship EAGER is not a good solution because:

1. It fetches unnecessary related data.
2. It increases memory consumption.
3. It can cause unnecessary joins or additional queries.
4. It can slow down API responses.
5. Multiple EAGER relationships can create complex and expensive queries.

**Best practice:** Use LAZY fetching by default and fetch the required relationships explicitly using JOIN FETCH, EntityGraph, or DTO projections.

## 5. Interview Answer

"I prefer LAZY fetching because it loads related entities only when required. However, accessing lazy relationships inside a loop can cause the N+1 problem, where one query fetches the main entities and additional queries fetch related entities individually. I solve this using JOIN FETCH, EntityGraph, batch fetching, or DTO projections depending on the use case."

## Quick Revision

| Concept | Meaning |
|---|---|
| LAZY | Load related data when accessed |
| EAGER | Load related data immediately |
| N+1 | One main query plus N additional queries |
| JOIN FETCH | Fetch related entities using a join |
| EntityGraph | Specify relationships to fetch for a query |
| Batch Fetching | Load related entities in batches |
| DTO Projection | Fetch only the required fields |
