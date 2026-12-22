package com.vibeguru; public class VibeGuruApplication {}
// TODO 1. Add the Spring Boot application annotation and main entry point.
// TODO 2. Keep component scanning rooted in com.vibeguru and separate configuration from business logic.
// TODO 3. Enable required features only as their modules are implemented. Avoid calling the ML service at startup.
// TODO 4. Smoke-test the packaged application on a configurable port without frontend or ML files.
// TODO 5. [Optional/JAVA] Run a Java 21 virtual-thread experiment with bounded database access. Compare p95 latency and throughput against the default executor.
// TODO 6. [Optional/INFRA] Plan a non-root Docker image, configurable port and graceful shutdown. Verify Kubernetes can replace a pod without losing committed messages.
