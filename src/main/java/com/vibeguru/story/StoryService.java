package com.vibeguru.story; public class StoryService {}
// TODO 1. Plan friends-only stories with an explicit audience and server-calculated 24-hour expiry.
// TODO 2. Check visibility, blocks and expiry on every read, including direct links.
// TODO 3. Clean up expired data separately without relying on the host staying awake.
// TODO 4. Test the expiry boundary with a fixed clock and no running scheduler.
// TODO 5. [Optional/EVENTS] Make expiry notifications idempotent and ignore stale events. Simulate two workers and confirm expired stories remain inaccessible.
