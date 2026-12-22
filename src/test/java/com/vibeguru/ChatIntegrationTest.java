package com.vibeguru; class ChatIntegrationTest {}
// TODO 1. Create a Spring Boot integration test with isolated PostgreSQL and fictional users.
// TODO 2. Verify accepted friends can send a movie card, save it and return to the original thread.
// TODO 3. Repeat a send and reconnect to verify exactly-once storage and ordered history.
// TODO 4. Test unauthorized subscriptions, blocked senders and a missing ML service.
// TODO 5. [Optional/EVENTS] Add a Kafka Testcontainers test that interrupts publishing, replays a duplicate and verifies a single downstream effect. Route persistent errors to a dead-letter topic.
// TODO 6. [Optional/QUALITY] Run concurrent chat tests in CI and collect sanitized latency and trace evidence for database, broker and WebSocket failures.
