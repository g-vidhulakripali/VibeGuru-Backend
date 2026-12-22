# VibeGuru-Backend

## Phase 1 checklist

- [ ] TODO 1. Add a Java 21 Maven wrapper and Spring Boot build with Web, Validation, Security, JPA, Flyway, PostgreSQL, WebSocket and test dependencies.
- [ ] TODO 2. Start with external configuration, migrations and health checks. Add authentication before any private endpoint.
- [ ] TODO 3. Implement movies, friends, private chat and watchlists. Agree on the request fields with the frontend before integrating.
- [ ] TODO 4. Add optional ML calls with the Java fallback. Verify the backend starts with ML disabled.
- [ ] TODO 5. Document local tests, a standalone Docker build and Render deployment using the injected port and Neon credentials. Keep secrets outside Git.

## Potential coverage across VibeGuru

These are optional learning goals shared by the three repositories. The Phase 1 checklist above takes priority. Keep each build independent. The first release must work without Kafka, a Kubernetes cluster, AWS credentials, a remote AI model or a signature service.

For each completed experiment, link the implementation, a repeatable test and the result. Record what failed and whether the change belongs in the pilot. Only describe verified work as implemented on a CV.

### 1. Advanced Java and Spring Boot

- [ ] TODO 6. [JAVA] In the backend, use Java 21 records for requests, Bean Validation for input and Spring Security for thread membership. Test authorization through both HTTP and WebSocket entry points.
- [ ] TODO 7. [JAVA] Implement transactional message sequencing and idempotent retries. Compare bounded concurrent requests with and without virtual threads. Report throughput, p95 latency and database pool saturation under the same load.

### 2. Distributed systems, Kafka and event-driven architecture

- [ ] TODO 8. [EVENTS] Persist a message and an outbox event in one PostgreSQL transaction. Publish a versioned MovieShared event keyed by thread ID. Include an event ID and sequence number. Exclude message text, tokens and personal profile data.
- [ ] TODO 9. [EVENTS] Run Kafka locally. Build an idempotent activity consumer with bounded retries and a dead-letter topic. Stop the broker, resume it and replay an event. Verify no lost messages or duplicate activity counts.

### 3. AWS, Docker, Kubernetes and Terraform

- [ ] TODO 10. [INFRA] Build independent Docker images for a local lab. Run them on a local Kubernetes cluster with resource limits and readiness checks. Roll out a version, interrupt a replica and demonstrate rollback.
- [ ] TODO 11. [INFRA] Design a separate Terraform exercise for AWS with an ECR image repository, an ECS Fargate service and least-privilege IAM roles. Run formatting and validation locally. Review estimated costs before any live deployment. Keep AWS provisioning outside the free pilot.

### 4. System design, automated testing and observability

- [ ] TODO 12. [QUALITY] Diagram send, commit, notification and offline recovery. Record why the first release uses a modular backend. Run independent CI checks with JUnit, Testcontainers, Playwright and pytest in their respective repositories.
- [ ] TODO 13. [QUALITY] Trace a request with OpenTelemetry. Export Micrometer metrics to Prometheus and chart p95 latency, reconnects, errors and consumer lag in Grafana. Inject an outage, verify an alert and redact all private content.

### 5. AI integration, retrieval-augmented generation and agentic workflows

- [ ] TODO 14. [AI] Build a RAG experiment over approved movie metadata. Retrieve by genre and runtime, rank relevant titles and ground each explanation in a returned movie ID. Compare retrieval recall and unsupported claims against the simple baseline.
- [ ] TODO 15. [AI] Prototype a movie-night planner that can search, filter and propose a shortlist. Allow only approved tools, bound steps and time, and require explicit confirmation before saving or sharing. Test cancellation, bad tool calls and unavailable models.

### 6. Post-quantum cryptography

- [ ] TODO 16. [PQC] In an isolated release experiment, sign a manifest of model version, feature schema and artifact digest with ML-DSA using an established provider. Use a separate JDK 25 verifier so the Java 21 backend stays unchanged. Keep signing keys outside the repositories.
- [ ] TODO 17. [PQC] Verify the manifest with a trusted public key and compare the artifact digest before promotion. Test a valid release, altered file, absent signature and unknown signer. Keep the last trusted version or baseline on failure. This experiment authenticates artifacts and does not encrypt chats.

References for the optional labs include [local Kubernetes tools](https://kubernetes.io/docs/tasks/tools/), [Terraform validation](https://developer.hashicorp.com/terraform/cli/commands/validate), [NIST FIPS 204](https://csrc.nist.gov/pubs/fips/204/final) and [JDK 25 signature providers](https://docs.oracle.com/en/java/javase/25/security/oracle-providers.html).
