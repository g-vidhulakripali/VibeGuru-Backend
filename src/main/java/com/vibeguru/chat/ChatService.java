package com.vibeguru.chat; public class ChatService {}
// TODO 1. Check active membership, friendship and blocks on reads, sends, replies and reactions.
// TODO 2. Allocate thread sequence numbers transactionally and persist each clientMessageId only once.
// TODO 3. Return the original result on identical retries. Reject conflicting reuse and cross-thread reply targets.
// TODO 4. Publish private events only after commit. Test parallel sends, retries and reconnect recovery.
