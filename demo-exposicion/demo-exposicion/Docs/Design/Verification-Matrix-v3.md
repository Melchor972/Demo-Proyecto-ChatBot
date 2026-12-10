# Final FR / NFR Verification Matrix — Delivery 3

**Verification Methods:** `D` = `PruebaDominio` (domain unit tests), `I` = `PruebaIntegracion` (6 HTTP chat integration checks), `F` = `PruebaFinal` (21 admin, JWT, CRUD, JSON, concurrency, retrieval, and privacy checks), `C` = Code/UI inspection, `P` = Pending production/institutional step.
Execution log: [Test-Results-v3.txt](../Deliverables/Test-Results-v3.txt).

| ID | Design / Implementation | Verification Evidence | Status |
| :--- | :--- | :--- | :--- |
| `FR01` | `SesionChatTemporal`, `ChatService`, `index.html` | `D`: expires at 1800 s with empty history; `I/F`: explicit close; `pagehide` best effort | Partial |
| `FR02` | `MotorRAGService`, `BaseConocimiento`, `OllamaClient` | `F`: lexical retrieval with institutional source URL; vector index & live Ollama test pending | Partial |
| `FR03` | `Intencion`, `BaseConocimiento` | `F`: keyword intent retrieval verified | Partial |
| `FR04` | `MotorRAGService` | `F`: fallback returned on missing match or after deletion | Partial |
| `FR05` | `BaseConocimiento` | `I`: out-of-scope query (`futbol`) triggers fallback | Partial |
| `FR06` | `ChatService` | `I/F`: anonymous UUID session creation | Implemented |
| `FR07` | `SesionChatTemporal` | `D`: add, list, and wipe in-memory messages; `C`: user & bot messages kept in memory | Implemented |
| `FR08` | `index.html` | `C`: visible privacy banner advising users not to enter personal data | Implemented |
| `FR09` | `AdminAuth`, `AdminController` | `F`: valid login (`200`), wrong password (`401`), missing/tampered JWT (`401`) | Implemented (local) |
| `FR10` | `DocumentoOficial`, `KnowledgeRepository` | `F`: save, list, update, delete, reload from disk; PDF extraction remains manual | Partial |
| `FR11` | `AdminController`, `Intencion` | `F`: create, retrieve, update (same ID), and delete intents via admin API | Implemented (local) |
| `FR12` | `KnowledgeRepository`, `BaseConocimiento` | `F`: edits immediately visible to chat queries without server restart | Partial |
| `FR13` | `ChatController`, `Json` | `I/F`: JSON request/response contract, HTTP `400` on invalid JSON, session close | Implemented |
| `FR14` | `MotorRAGService`, `index.html` | `C`: readable text and source URL displayed; full Markdown renderer pending | Partial |
| `FR15` | `BaseConocimiento` | `P`: load verified faculty procedure documents via `/admin` | Pending |
| `FR16` | `MotorRAGService` | `P`: verify final directory of external university office contacts | Pending |
| `NFR01` | `MotorRAGService`, `OllamaClient` | `F`: local query measured under 5 s (59 ms); full LLM benchmark pending | Partial |
| `NFR02` | `App`, `ChatService` | `F`: 8 concurrent session-creation requests passed without errors | Partial |
| `NFR03` | `RateLimit` | `C`: 60 req/min chat and 20 req/min admin returning HTTP `429` | Partial |
| `NFR04` | `AdminAuth` | `F`: blocks missing/tampered JWT; loopback HTTP locally (production HTTPS pending) | Partial |
| `NFR05` | `ChatService`, `KnowledgeRepository` | `F`: `knowledge.properties` confirmed free of user `question` content; no chat logging | Partial |
| `NFR06` | `Json`, `DocumentoOficial`, views | `F`: rejects non-institutional URLs (`400`) and invalid JSON (`400`); `C`: safe `textContent` | Partial |
| `NFR07` | MVC packages (`model`, `controller`, `service`, `repository`) | `C`: encapsulated state, clear layer responsibilities, `HttpHandler` polymorphism | Partial |
| `NFR08` | [API-Contract.md](API-Contract.md) | `C`: documented endpoints, payloads, and status codes (interactive Swagger pending) | Partial |
| `NFR09` | `MotorRAGService` | `F`: responses strictly grounded in stored records; fallback on no match | Partial |
| `NFR10` | Production Infrastructure | `P`: >= 98% uptime tracking requires production hosting | Pending |
| `NFR11` | `.github/workflows/ci.yml`, `scripts/test.sh` | `D/I/F` pass locally; GitHub Actions runs `scripts/test.sh` on push/PR | Partial |
| `NFR12` | Java 17 / Ollama | `P`: Docker container packaging pending | Pending |
| `NFR13` | Views & Services | `C`: clear, structured responses reviewed in UI | Partial |
| `NFR14` | `index.html`, `admin.html` | `C`: responsive viewport and flexible CSS layout | Partial |
