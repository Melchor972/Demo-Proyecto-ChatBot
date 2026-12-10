# Class Diagram — Delivery 3 (Final MVC Architecture)

```mermaid
classDiagram
class App
class ChatController {
 +handle(HttpExchange)
}
class AdminController {
 +handle(HttpExchange)
}
class RateLimit {
 +handle(HttpExchange)
}
class ChatService {
 -Map sessions
 +create() String
 +ask(id,question) String
 +end(id)
 +close()
}
class SesionChatTemporal {
 -String idSesion
 -Instant ultimaActividad
 -List historialEnMemoria
 +agregarMensaje(Mensaje)
 +validarInactividad30Min() boolean
 +destruirSesionYMemoria()
 +obtenerHistorial() List
}
class Mensaje {
 -String contenidoTexto
 -Instant fechaHora
 -RemitenteTipo remitente
 +getContenido() String
}
class EstadoSesion {
 <<enumeration>>
 ACTIVA
 EXPIRED_30MIN
 DESTRUIDA
}
class RemitenteTipo {
 <<enumeration>>
 USUARIO
 BOT
 SISTEMA
}
class MotorRAGService {
 +procesarConsulta(question) String
}
class OllamaClient {
 +extract(question,source) Optional
}
class BaseConocimiento {
 +buscar(question) Optional
}
class Intencion {
 +evaluarCoincidencia(texto) boolean
 +obtenerRespuestaEstatica() String
}
class DocumentoOficial {
 <<record>>
 +String id
 +String titulo
 +String texto
 +String fuente
 +String tipo
 +String claves
}
class KnowledgeRepository {
 -Path file
 -Map items
 +list() List
 +put(DocumentoOficial)
 +delete(id)
}
class AdminAuth {
 +login(user,password) Optional
 +valid(authorization) boolean
}
class HttpHandler {
 <<interface>>
 +handle(HttpExchange)
}
App ..> ChatController
App ..> AdminController
App ..> RateLimit
HttpHandler <|.. ChatController
HttpHandler <|.. AdminController
HttpHandler <|.. RateLimit
RateLimit --> HttpHandler
ChatController --> ChatService
ChatService "1" *-- "0..*" SesionChatTemporal
SesionChatTemporal "1" *-- "0..*" Mensaje
SesionChatTemporal --> EstadoSesion
Mensaje --> RemitenteTipo
ChatService --> MotorRAGService
MotorRAGService --> OllamaClient
MotorRAGService --> BaseConocimiento
BaseConocimiento --> KnowledgeRepository
BaseConocimiento ..> Intencion
KnowledgeRepository "1" o-- "0..*" DocumentoOficial
AdminController --> KnowledgeRepository
AdminController --> AdminAuth
```

---

## Major Design Iterations Across Deliveries

1. **Delivery 1 ([Class-Diagram-v1.md](Class-Diagram-v1.md)):** Established core entities (`SesionChatTemporal`, `Mensaje`, `Intencion`) and the conceptual design for RAG and admin management.
2. **Delivery 2 ([Class-Diagram-v2.md](Class-Diagram-v2.md)):** Separated HTTP transport (`ChatController`), orchestration (`ChatService`), presentation (`index.html`), and domain entities (`model/`).
3. **Delivery 3 (Final):** Introduced `KnowledgeRepository` for isolated local persistence, `AdminAuth` for HS256 JWT tokens, `RateLimit` wrapping `HttpHandler` instances via the Decorator pattern, and `MotorRAGService` + `BaseConocimiento` + `OllamaClient` for source-backed retrieval. `DocumentoOficial` was refined into an immutable Java `record` validating institutional HTTPS URLs. Both `AdminController` and `BaseConocimiento` share the same repository instance so updates take effect immediately without restarting.
