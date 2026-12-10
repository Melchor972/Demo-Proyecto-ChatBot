# Class Diagram — Delivery 2 (MVC Refactor)

In Delivery 2, the Delivery 1 domain classes were organized under `fmatbot.model` and integrated with an embedded Java 17 HTTP server (`App`), `ChatController`, `ChatService`, and the browser view (`index.html`). The conceptual RAG and admin modules from [Class-Diagram-v1.md](Class-Diagram-v1.md) were deferred to Delivery 3.

```mermaid
classDiagram
 class App
 class ChatController {
   +handle(HttpExchange) void
 }
 class ChatService {
   -Map sessions
   -List intents
   +create() String
   +ask(String id, String q) String
   +end(String id) void
   -purge() void
   +close() void
 }
 class SesionChatTemporal {
   -String idSesion
   -Instant ultimaActividad
   -List historialEnMemoria
   +agregarMensaje(Mensaje) void
   +validarInactividad30Min() boolean
   +destruirSesionYMemoria() void
   +obtenerHistorial() List
 }
 class Mensaje {
   -String contenidoTexto
   -Instant fechaHora
   +getContenido() String
 }
 class Intencion {
   -List palabrasClave
   -String respuestaEstaticaDirecta
   +evaluarCoincidencia(String) boolean
   +obtenerRespuestaEstatica() String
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
 App --> ChatController
 App --> ChatService
 ChatController --> ChatService
 ChatService "1" *-- "0..*" SesionChatTemporal
 ChatService "1" o-- "3" Intencion
 SesionChatTemporal "1" *-- "0..*" Mensaje
 SesionChatTemporal --> EstadoSesion
 Mensaje --> RemitenteTipo
```

**Flow:** `View (index.html)` -> `HTTP` -> `ChatController` (`HttpHandler`) -> `ChatService` -> `Model`.
