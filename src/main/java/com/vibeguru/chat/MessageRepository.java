package com.vibeguru.chat; public interface MessageRepository {}
// TODO 1. Define the message entity mapping and extend a Spring Data repository once dependencies are ready.
// TODO 2. Fetch bounded authorized history ordered by thread sequence and find prior sends by actor and clientMessageId.
// TODO 3. Use database constraints and transaction-safe sequence allocation for concurrent writes.
// TODO 4. Test pagination and uniqueness using real PostgreSQL in Testcontainers.
// TODO 5. [Optional/JAVA] Compare optimistic retries and row locks under concurrent writes. Document transaction isolation, contention and ordering guarantees.
// TODO 6. [Optional/EVENTS] Test atomic rollback of both the message and outbox insert using PostgreSQL Testcontainers.
