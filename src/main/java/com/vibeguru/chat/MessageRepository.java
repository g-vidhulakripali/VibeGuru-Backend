package com.vibeguru.chat; public interface MessageRepository {}
// TODO 1. Define the message entity mapping and extend a Spring Data repository once dependencies are ready.
// TODO 2. Fetch bounded authorized history ordered by thread sequence and find prior sends by actor and clientMessageId.
// TODO 3. Use database constraints and transaction-safe sequence allocation for concurrent writes.
// TODO 4. Test pagination and uniqueness using real PostgreSQL in Testcontainers.
