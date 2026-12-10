# Use Case Evolution & Executable Scenarios

This document tracks the refinement of the baseline [Use Case Specifications](Use-Case.md) across implementation deliveries.

![Use Case Diagram](use-case-diagram.svg)

---

## Delivery 2: Executable Web Prototype Scenarios

| Case ID | Scenario | Main Flow | Exceptions / Alternatives | Acceptance Check |
| :--- | :--- | :--- | :--- | :--- |
| **UC-V2-01** | Create Anonymous Session | Open chat view and send first message to create session UUID. | Network error -> display status message. | HTTP `201` with new UUID. |
| **UC-V2-02** | Ask Academic Question | Send query, match keyword intent, return answer. | No match -> fallback; empty query -> HTTP `400`. | Grounded response without fabricated data. |
| **UC-V2-03** | End Session | Click **End Session** and purge in-memory history. | Reusing closed/expired session ID -> HTTP `404`. | HTTP `200` on close; `404` on follow-up. |
| **UC-V2-04** | Inactivity Timeout | Expire session after 30 minutes idle. | Abrupt tab close -> background timer clears memory. | Verified in `PruebaDominio` with controlled clock. |

```mermaid
flowchart LR
 U[Anonymous Visitor] --> A((Create Session))
 U --> B((Ask Question))
 B --> C((Match Intent))
 B --> D((Fallback Routing))
 U --> E((End Session))
 T[System Timer] --> F((Expire Session))
 G[Administrator] -. Delivery 3 .-> H((Manage Documents & Intents))
```

---

## Delivery 3: Final Functional Scenarios (Chat + Admin Panel)

| Story / Case | Main Flow | Exceptions & Acceptance Criteria |
| :--- | :--- | :--- |
| **US-F1 Query with Source** | Create session, send JSON `{"question":"..."}`, retrieve matching entry from `BaseConocimiento`, display answer and verified UADY URL. | No match -> fallback. Closed session -> HTTP `404`. Malformed JSON -> HTTP `400`. |
| **US-F2 Manage Knowledge Base** | Admin login via JWT, save record with HTTPS UADY source, list records, update by reusing ID, delete record. | Missing/tampered JWT -> HTTP `401`. Non-institutional URL -> HTTP `400`. Deleted record -> query returns fallback. |
| **US-F3 Maintain Privacy** | Chat messages remain strictly in memory; explicit close or 30-min timeout removes them. | `data/knowledge.properties` never contains user queries (`PruebaFinal` verified). |
| **US-F4 Optional Local LLM** | Enable Ollama model (`FMAT_OLLAMA_MODEL`); extract grounded excerpt from retrieved text. | If Ollama is offline or fails, return stored text directly without failing the request. |

```mermaid
flowchart LR
 A[Visitor] --> C((Query with Source))
 A --> S((Create / End Session))
 C --> F((Fallback))
 B[Administrator] --> L((JWT Login))
 B --> K((Knowledge CRUD))
 K -. requires .-> L
 C --> R((Retrieve Knowledge))
 K --> R
```
