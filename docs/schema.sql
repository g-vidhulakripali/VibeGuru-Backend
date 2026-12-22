CREATE TABLE movies (id UUID PRIMARY KEY, title TEXT NOT NULL);
-- TODO 1. Expand the draft with movie metadata, users, unique handles, friendships and blocks. Move reviewed SQL into a Flyway migration before first startup.
-- TODO 2. Add threads, members, messages, watchlist entries and story expiry timestamps with foreign keys.
-- TODO 3. Enforce unique watchlist entries, per-sender request IDs and per-thread sequences. Index the conversation history query.
-- TODO 4. Test a clean PostgreSQL migration, duplicate inserts and constraints. Use new versioned migrations for later changes.
-- TODO 5. [Optional/EVENTS] Design an outbox with a unique event ID, thread sequence, schema version and dispatch status. Add a consumer receipt table keyed by consumer and event ID.
-- TODO 6. [Optional/QUALITY] Compare query plans for history pagination and pending outbox rows on representative synthetic data.
