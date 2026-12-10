# Object-Oriented Design

- [Original Class Diagram (PDF)](Original-Class-Diagram.pdf)
- [Delivery 1 Class Diagram (Mermaid)](Class-Diagram-v1.md)

---

## OOP Relationships & Design Decisions

- **Composition:** `SesionChatTemporal` owns its `Mensaje` instances; destroying or expiring a session deletes all messages from memory (`FR01`, `FR07`).
- **Aggregation:** `BaseConocimiento` aggregates `Intencion` and `DocumentoOficial` entries so knowledge records can be added, updated, or removed independently (`FR10`, `FR11`).
- **Enumerations & Encapsulation:** `EstadoSesion` and `RemitenteTipo` enforce valid states, while internal fields stay private behind domain methods.
- **No Artificial Inheritance:** Because student sessions are strictly anonymous, no unnecessary user inheritance tree is forced.

---

## Initial Requirements-to-Design Mapping

| Requirements | Design Classes / Components |
| :--- | :--- |
| `FR01`, `FR06`, `FR07` | `SesionChatTemporal`, `Mensaje`, `EstadoSesion`, `RemitenteTipo` |
| `FR02`-`FR05`, `FR15`-`FR16` | `MotorRAGService`, `BaseConocimiento`, `Intencion`, `DocumentoOficial` |
| `FR09`-`FR12` | `Administrador`, `BaseConocimiento`, `DocumentoOficial`, `Intencion` |
| `FR13`-`FR14` | `MotorRAGService`, `Mensaje`, HTTP Controller layer |
| `FR08`, `NFR14` | Responsive web view |
| `NFR01`-`NFR06`, `NFR09`-`NFR10` | Services, security controls, and runtime infrastructure |
| `NFR07`-`NFR08`, `NFR11`-`NFR13` | Layered architecture, API contract, tests, and CI |

---

## Delivery 2 MVC Architecture

- [Delivery 2 Class Diagram (Mermaid)](Class-Diagram-v2.md)
- [Delivery 2 Traceability Matrix](Traceability-v2.md)

| Layer | Package / Location | Responsibility |
| :--- | :--- | :--- |
| **Model** | `src/main/java/fmatbot/model/` | Domain entities (`SesionChatTemporal`, `Mensaje`, `Intencion`, `EstadoSesion`, `RemitenteTipo`). |
| **View** | `src/main/resources/view/index.html` | Browser chat UI displaying privacy notice and sending HTTP requests. |
| **Controller** | `src/main/java/fmatbot/controller/ChatController.java` | Handles `/api/v1/chat/*` routes via JDK `HttpHandler` polymorphism. |
| **Service** | `src/main/java/fmatbot/service/ChatService.java` | Manages in-memory sessions, 30-min periodic cleanup, intent matching, and fallback. |

---

## Delivery 3 Full MVC & Data Access Architecture

- [Delivery 3 Final Class Diagram (Mermaid)](Class-Diagram-v3.md)
- [Final FR/NFR Verification Matrix](Verification-Matrix-v3.md)
- [Local REST API Contract](API-Contract.md)

```mermaid
flowchart LR
 U[Student / Administrator] --> V[HTML Views: index.html & admin.html]
 V -->|HTTP JSON| C[ChatController / AdminController / RateLimit]
 C --> S[ChatService / AdminAuth]
 S --> M[Model: SesionChatTemporal / Mensaje / Intencion / DocumentoOficial]
 S --> R[MotorRAGService / BaseConocimiento]
 R --> D[KnowledgeRepository]
 C --> D
 D --> P[(Local Properties File)]
 R -. optional .-> O[Ollama Local LLM]
```

| Layer | Package / Location | Responsibility |
| :--- | :--- | :--- |
| **Model** | `src/main/java/fmatbot/model/` | Core entities plus immutable `DocumentoOficial` Java record with institutional URL validation. |
| **View** | `src/main/resources/view/` | Student chat (`index.html`) and JWT-authenticated admin panel (`admin.html`). |
| **Controller** | `src/main/java/fmatbot/controller/` | `ChatController`, `AdminController`, and `RateLimit` (`HttpHandler` decorator enforcing per-IP throttling). |
| **Service** | `src/main/java/fmatbot/service/` | `ChatService`, `AdminAuth` (HS256 JWT), `MotorRAGService`, `BaseConocimiento`, and optional `OllamaClient`. |
| **Repository** | `src/main/java/fmatbot/repository/` | `KnowledgeRepository` encapsulating persistent local storage of documents and intents (never stores chats). |
| **Utility** | `src/main/java/fmatbot/util/` | Zero-dependency `Json` parser and serializer. |
