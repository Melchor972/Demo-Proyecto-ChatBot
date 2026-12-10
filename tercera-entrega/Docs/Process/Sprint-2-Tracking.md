# Sprint 2 Process Tracking — Delivery 2

The baseline [Meeting Minutes (2026-09-29)](Meeting-Minutes-2026-09-29.md) remain archived for continuity. During Sprint 2, tasks were reviewed weekly against acceptance criteria before pushing to `segunda-entrega`.

---

## Activity Tracking Log

| Activity | Status | Owner | Evidence |
| :--- | :---: | :--- | :--- |
| Requirements & UML v2 refinement | Completed | Angel Eduardo Morales Ruiz & Melchor Emmanuel Ya Pérez | `Docs/Requirements/`, `Docs/Design/` |
| MVC refactor (`model`, `service`, `controller`) | Completed | Fernando Gael Ramos Barabato | `src/main/java/fmatbot/` |
| Responsive chat UI & privacy banner | Completed | Melchor Emmanuel Ya Pérez | `src/main/resources/view/index.html` |
| Domain & HTTP integration tests | Completed | Fernando Gael Ramos Barabato | `Docs/Deliverables/Test-Results-v2.txt` |
| Branch publishing & CI verification | Ready | Angel Eduardo Morales Ruiz | `segunda-entrega` branch |

---

## Key Decisions & Conflict Resolutions

- **Scope alignment:** Confirmed visitor sessions remain anonymous with zero persistent chat logs; JWT admin management was cleanly deferred to Sprint 3.
- **Zero-dependency stack:** Chose JDK 17's embedded `HttpServer` so every teammate can compile, test, and run the prototype consistently without external build servers or paid APIs.
