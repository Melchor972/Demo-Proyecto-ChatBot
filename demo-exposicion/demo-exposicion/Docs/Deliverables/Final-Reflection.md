# Final Reflection — Competencies and Course Improvement Areas

## Generic and Specific Competencies Developed

- **Technical Communication:** Presenting requirements, UML/MVC evolution, verification results, and technical trade-offs clearly in English documentation and live system demonstrations.
- **Team Collaboration & Process Discipline:** Working across three defined roles (Scrum Master, UI/UX Designer, and Backend & Frontend Developer) across three incremental deliveries using Git branches, sprint plans, and cumulative contribution metrics.
- **Problem Solving & Privacy by Design:** Architecting a clean separation between persistent institutional knowledge (`KnowledgeRepository`) and ephemeral in-memory visitor chat sessions (`SesionChatTemporal`) so student privacy is upheld by construction.
- **Object-Oriented Design & Full MVC:** Evolving a small domain prototype into a layered Java 17 MVC application using encapsulation, composition, aggregation, immutable records (`DocumentoOficial`), and `HttpHandler` polymorphism (including `RateLimit` as a decorator).
- **Software Verification & Quality Assurance:** Validating session timeouts, JSON payloads, JWT authentication, CRUD persistence, concurrent session creation, and fallback behavior through repeatable automated test suites (`PruebaDominio`, `PruebaIntegracion`, `PruebaFinal`).

---

## Constructive Course Improvement Areas

1. **Mid-Semester Traceability Checkpoint:** Adding a short guided review showing one complete `FR -> Class -> Test` example before Delivery 2 would help teams catch design-to-code mismatches earlier.
2. **Hands-On Git Branching & CI Workshop Before Sprint 1:** Running a brief practical lab on multi-branch workflows, pull requests, and GitHub Actions at the start of the semester would strengthen version-control habits and commit traceability from day one.
3. **Practical Web Security Mini-Lab:** Including a focused session on JWT validation, input sanitization, rate limiting, and environment-variable secret handling would clarify the boundary between a local academic prototype and production deployment.
4. **Pre-Delivery Live Demo Peer Review:** Scheduling a short rehearsal checkpoint before the final English presentation would help teams verify live demos under time constraints and refine technical explanations.
