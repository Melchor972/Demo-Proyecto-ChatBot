# Requirements-to-Design Traceability — Delivery 2

| Requirement | Design / Implementation Component | Verification Method | Delivery 2 Status |
| :--- | :--- | :--- | :--- |
| `FR01` | `SesionChatTemporal`, `ChatService` | `PruebaDominio`, HTTP session close | Partial (tab close best effort) |
| `FR02` | `MotorRAGService` (v1 design) | Retrieval & official corpus test | Planned for Delivery 3 |
| `FR03` | `Intencion`, `ChatService` | Keyword query test (`constancias`) | Partial |
| `FR04`, `FR05`, `FR16` | `ChatService` | Out-of-scope query (`futbol`) fallback check | Partial |
| `FR06`, `FR07` | `SesionChatTemporal`, `Mensaje` | `PruebaDominio`, HTTP session flow | Implemented |
| `FR08` | `src/main/resources/view/index.html` | UI inspection | Implemented |
| `FR09`-`FR12` | Admin & Knowledge modules | JWT, CRUD, live reload | Planned for Delivery 3 |
| `FR13` | `ChatController` | `PruebaIntegracion` | Partial (JSON body in v3) |
| `FR14`-`FR15` | `Mensaje`, Web View, Retrieval | Formatted links & verified docs | Planned for Delivery 3 |
| `NFR01`-`NFR04` | Services, Rate Limit, Security | Latency, concurrency, rate limit, JWT | Planned for Delivery 3 |
| `NFR05`-`NFR06` | `ChatService`, `index.html` | Log check & safe `textContent` rendering | Partial |
| `NFR07` | MVC packages | Architecture & code review | Partial |
| `NFR08`-`NFR10` | API contract, Retrieval, Hosting | Contract checks & uptime tracking | Planned for Delivery 3 |
| `NFR11` | `.github/workflows/ci.yml`, `scripts/test.sh` | Local test runs + CI workflow | Partial |
| `NFR12` | Deployment packaging | Containerized runtime | Planned |
| `NFR13`-`NFR14` | Web view & bot messages | Tone review & responsive layout check | Partial |
