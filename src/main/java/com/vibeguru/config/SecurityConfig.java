package com.vibeguru.config; public class SecurityConfig {}
// TODO 1. Define a Spring Security filter chain with explicit public routes and authenticated private routes.
// TODO 2. Validate short-lived JWTs, constrain CORS and configure CSRF protection for the chosen credential transport.
// TODO 3. Reject unknown origins, expired access and unauthorized requests. Never log tokens.
// TODO 4. Test anonymous, authenticated and forbidden requests against each endpoint group.
// TODO 5. [Optional/JAVA] Add method-level access checks and deny-by-default tests for new endpoints. Ensure planner actions use the current user's permissions.
// TODO 6. [Optional/PQC] Document a separate release verification trust boundary. Keep model signing keys independent of chat authentication and token keys.
