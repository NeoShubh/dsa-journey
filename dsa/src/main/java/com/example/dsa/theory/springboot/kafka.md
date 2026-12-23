
# Apache Kafka – Partitions, Consumer Groups and Duplicate Messages

## 1. Kafka Basics

Kafka is a distributed event streaming platform used for asynchronous communication between microservices.

Example: In a Loan Processing Platform, Loan Service publishes loan stage events, and Loan History Service consumes them.

### Important Terminologies

| Term | Meaning |
|---|---|
| Topic | A category where Kafka stores messages. Example: `loan-stage-events`. |
| Partition | A smaller division of a topic where messages are stored in order. |
| Message/Event | Actual data sent to Kafka. Example: `LoanApproved`. |
| Broker | A Kafka server that stores and serves messages. |
| Producer | An application that publishes messages to Kafka. |
| Consumer | An application that reads messages from Kafka. |
| Consumer Group | A group of consumers working together to process a topic. |
| Offset | The position of a message inside a partition. |
| Message Key | Used to decide which partition receives a message. Example: `loanId`. |

## 2. Kafka Partitions

A topic is divided into multiple partitions to allow parallel processing and better scalability.

Example:

Topic: `loan-stage-events`

- Partition 0
- Partition 1
- Partition 2

**Important points:**

- Each partition stores an ordered sequence of messages.
- Kafka can distribute partitions across different brokers.
- Multiple consumers can process different partitions in parallel.
- Ordering is guaranteed within a partition, not across the entire topic.

### Message Key

A message key helps Kafka decide which partition should receive a message.

Example: Use `loanId` as the message key.

All events for the same loan will normally go to the same partition, preserving their order.

## 3. Consumer Groups

A consumer group allows multiple consumers to share the workload of reading messages from a topic.

Example:

- Topic: `loan-stage-events`
- Consumer Group: `loan-stage-history-group`
- Three consumers.

Kafka distributes the topic's partitions among consumers in the group.

### Partition Assignment

Suppose a topic has 3 partitions:

| Consumers in Group | Partition Assignment |
|---|---|
| 1 consumer | One consumer reads all 3 partitions |
| 2 consumers | One gets 2 partitions, another gets 1 |
| 3 consumers | Each gets 1 partition |
| 4 consumers | One consumer remains idle |

**Important rule:** Within a consumer group, one partition is assigned to only one consumer at a time.

## 4. Multiple Consumer Groups

Different consumer groups receive the same topic messages independently.

Example:

Topic: `loan-stage-events`

- Group A: Loan History Service
- Group B: Notification Service

Both groups receive all the events independently.

However, consumers within the same group share the workload.

**Remember:**

- Same consumer group → Consumers share the workload.
- Different consumer groups → Each group receives its own copy of the topic's messages.

This allows multiple microservices to consume the same events independently.

## 5. Duplicate Messages

Kafka consumers can sometimes receive the same message more than once.

This can happen when:

1. A consumer processes a message.
2. The consumer crashes before committing its offset.
3. After restarting, Kafka delivers the same message again.

### How to Handle Duplicate Messages?

Use **Idempotent Consumers**.

An idempotent consumer ensures that processing the same message multiple times produces the same final result as processing it once.

Example:

- Every event has a unique `eventId`.
- Before processing, check whether the event has already been processed.
- Store processed event IDs in the database.
- If the event already exists, skip processing.

For production systems, use a unique database constraint and perform the deduplication check and business update atomically.

## 6. Quick Revision

| Concept | Key Point |
|---|---|
| Topic | Stores related messages |
| Partition | Enables parallel processing and maintains ordering |
| Broker | Kafka server |
| Producer | Publishes messages |
| Consumer | Reads messages |
| Consumer Group | Shares workload among consumers |
| Offset | Tracks message position |
| Message Key | Determines partition assignment |
| Duplicate Message | Same event delivered more than once |
| Idempotent Consumer | Prevents duplicate business processing |

## 7. Interview Answer

"In my Loan Processing Platform, I use Kafka for asynchronous communication between microservices. Topics are divided into partitions for parallel processing. Consumer groups allow multiple consumers to share the workload, while different consumer groups can independently consume the same events.

I also handle duplicate messages using unique event IDs and idempotent consumer logic so that the same event doesn't cause duplicate business operations."
