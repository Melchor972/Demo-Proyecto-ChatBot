# Sprint 3 Plan & Tracking Log — Final Delivery

- **Duration:** 2 weeks
- **Sprint Goal:** Complete the full MVC architecture with persistent knowledge management, JWT admin authentication, JSON REST API, source-backed retrieval, optional local LLM adapter, per-IP rate limiting, and full FR/NFR verification.

---

## Sprint 3 Backlog

| Task ID | Description | Points | Acceptance Criteria | Owner | Evidence |
| :--- | :--- | :---: | :--- | :--- | :--- |
| `S3-01` | Persistent `KnowledgeRepository` & institutional URL check | 5 | Create, list, update, delete, and reload records without persisting chats | Fernando Gael Ramos Barabato | `KnowledgeRepository.java`, `DocumentoOficial.java` |
| `S3-02` | JWT auth, `AdminController`, `Json`, and `RateLimit` | 5 | Valid/invalid login, tampered JWT rejection, JSON checks, HTTP `429` throttling | Fernando Gael Ramos Barabato | `AdminAuth.java`, `AdminController.java`, `Json.java`, `RateLimit.java` |
| `S3-03` | Retrieval service & optional Ollama adapter | 5 | Source-backed lexical retrieval, instant reload, fallback on no match | Fernando Gael Ramos Barabato | `MotorRAGService.java`, `BaseConocimiento.java`, `OllamaClient.java` |
| `S3-04` | Student chat JSON upgrade & admin CRUD view | 3 | Responsive views, JSON requests, admin login/edit/delete forms | Melchor Emmanuel Ya Pérez | `src/main/resources/view/index.html`, `admin.html` |
| `S3-05` | Expanded test suite & 30-req verification matrix | 5 | All 21 final checks + domain & integration suites pass; full verification table | Fernando Gael Ramos Barabato & Angel Eduardo Morales Ruiz | `PruebaFinal.java`, `Docs/Design/Verification-Matrix-v3.md` |
| `S3-06` | Final reflection, cumulative metrics & release branches | 2 | English docs, cumulative contribution table, course reflection, `tercera-entrega` branch | Angel Eduardo Morales Ruiz & Full Team | `Docs/Deliverables/Final-Reflection.md`, `Contributions-v3-Cumulative.md` |

---

## Sprint 3 Coordination Log

| Checkpoint | Participants | Agreement / Resolution | Outcome |
| :--- | :--- | :--- | :--- |
| **Kickoff** | Angel, Melchor, Fernando | Replaced v2 static replies with `KnowledgeRepository` backed by a local `.properties` file to avoid external DB setup overhead during local demos. | Clean Repository layer with instant persistence. |
| **Mid-Sprint Review** | Angel, Melchor, Fernando | Enforced HTTPS UADY source validation on admin entries and ensured `data/knowledge.properties` is excluded in `.gitignore` and never writes user queries. | Verified by `PruebaFinal` privacy & security checks. |
| **Final Check** | Angel, Melchor, Fernando | Ran `PruebaDominio`, `PruebaIntegracion` (6/6), and `PruebaFinal` (21/21), then finalized the 30-requirement verification matrix. | `Docs/Deliverables/Test-Results-v3.txt` & `Verification-Matrix-v3.md`. |
