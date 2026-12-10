# Sprint 2 Plan — Delivery 2

- **Duration:** 2 weeks
- **Sprint Goal:** Evolve the Delivery 1 domain classes into a local Java 17 MVC web prototype with anonymous sessions, keyword routing, fallback handling, and automated HTTP integration tests.

---

## Sprint Backlog

| Task ID | Description | Points | Owner | Deliverable | Evidence |
| :--- | :--- | :---: | :--- | :--- | :--- |
| `S2-01` | Refine requirements, use cases, and UML v2 | 3 | Angel Eduardo Morales Ruiz & Melchor Emmanuel Ya Pérez | Updated specs & MVC class diagram | `Docs/Requirements/`, `Docs/Design/Class-Diagram-v2.md` |
| `S2-02` | Refactor `model` package and build `ChatService` | 5 | Fernando Gael Ramos Barabato | In-memory sessions, 30-min timer, 3 intents + fallback | `src/main/java/fmatbot/model/`, `service/ChatService.java` |
| `S2-03` | Build `ChatController`, `App`, and web chat UI | 5 | Fernando Gael Ramos Barabato & Melchor Emmanuel Ya Pérez | Working local chat at `http://127.0.0.1:8080` | `controller/ChatController.java`, `view/index.html` |
| `S2-04` | Add HTTP integration tests and CI script | 3 | Fernando Gael Ramos Barabato & Angel Eduardo Morales Ruiz | Domain + 6 HTTP integration checks | `PruebaIntegracion.java`, `scripts/test.sh` |
| `S2-05` | Publish `segunda-entrega` branch & demo video | 2 | Full Team | Branch `segunda-entrega` & video link | GitHub branch `segunda-entrega` |

---

## Sprint Cadence

- **Week 1:** Completed `S2-01` through `S2-03` to establish the MVC skeleton and live local chat interface.
- **Week 2:** Completed `S2-04` and `S2-05`, verified all domain and HTTP integration tests locally, and audited traceability against the Delivery 2 rubric.
