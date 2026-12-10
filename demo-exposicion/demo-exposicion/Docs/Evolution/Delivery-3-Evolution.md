# Product Evolution — Deliveries 1, 2, and 3 (Final)

| Aspect | Delivery 1 | Delivery 2 | Delivery 3 (Final) |
| :--- | :--- | :--- | :--- |
| **Product** | Initial problem & domain spec | Local MVC web prototype | Complete local web app + admin knowledge panel |
| **Requirements** | Initial 16 FR & 14 NFR | Refined criteria & traceability | Final verified catalog ([Verification Matrix](../Design/Verification-Matrix-v3.md)) |
| **Class Diagram** | Conceptual domain classes | Partial MVC diagram | Final diagram matching all Java packages ([Class-Diagram-v3.md](../Design/Class-Diagram-v3.md)) |
| **Architecture** | Domain classes only | Partial MVC (Model, View, Controller, Service) | Full MVC + Data Access (`KnowledgeRepository`) + `RateLimit` + `AdminAuth` |
| **Knowledge Base** | Conceptual only | 3 hardcoded demo intents | Admin CRUD panel with persistent local storage, UADY source validation & optional Ollama adapter |
| **API** | Planned | Plain-text chat input / JSON output | Full JSON REST API for chat & JWT-protected admin endpoints ([API-Contract.md](../Design/API-Contract.md)) |
| **Testing** | `PruebaDominio` | Domain + 6 HTTP checks | Domain + 6 HTTP checks + 21 final verification checks ([Test-Results-v3.txt](../Deliverables/Test-Results-v3.txt)) |
| **Contributions** | Delivery 1 split | Delivery 2 split | Cumulative project table ([Contributions-v3-Cumulative.md](../Process/Contributions-v3-Cumulative.md)) |
| **GitHub** | `primera-entrega` | `segunda-entrega` | One dedicated branch per delivery + updated `main` |

Key milestone in Delivery 3: hardcoded demo responses from Delivery 2 were replaced by a persistent, admin-managed knowledge store while ensuring student chat histories remain strictly ephemeral in memory.
