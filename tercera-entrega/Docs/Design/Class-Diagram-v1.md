# Class Diagram — Delivery 1 (Initial Domain Model)

```mermaid
classDiagram
  %% TEMPORARY SESSION & IN-MEMORY CHAT MODULE (FR01, FR06, FR07, FR08)
  class SesionChatTemporal {
    -String idSesion
    -DateTime fechaCreacion
    -DateTime ultimaActividad
    -EstadoSesion estado
    -List~Mensaje~ historialEnMemoria
    +agregarMensaje(m: Mensaje) void
    +validarInactividad30Min() bool
    +destruirSesionYMemoria() void
    +obtenerHistorial() List~Mensaje~
  }

  class Mensaje {
    -String idMensaje
    -String contenidoTexto
    -DateTime fechaHora
    -RemitenteTipo remitente
    -List~String~ enlacesMarkdown
    +getContenido() String
    +formatearRespuestaJSON() String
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

  %% ADMIN & JWT SECURITY MODULE (FR09, FR10, FR11, NFR04)
  class Administrador {
    -String idAdmin
    -String usuario
    -String contrasenaHash
    +autenticar(credenciales: String) String
    +subirDocumentoOficial(doc: DocumentoOficial) void
    +gestionarIntenciones(i: Intencion) void
  }

  %% RAG ENGINE & KNOWLEDGE BASE MODULE (FR02-FR05, NFR01, NFR05)
  class MotorRAGService {
    -float umbralConfianzaMinimo
    -String modeloLLMLocal
    -int tiempoLimiteMs
    +procesarConsulta(preguntaRaw: String) Mensaje
    -sanitizarEntrada(texto: String) String
    -evaluarPertenenciaContexto(pregunta: String) bool
    -generarRespuestaCanalizacionDirecta() String
  }

  class BaseConocimiento {
    -List~DocumentoOficial~ documentos
    -List~Intencion~ listaIntenciones
    -DateTime ultimaIndexacion
    +buscarRespuestaSemantica(consulta: String) String
    +reindexarVectoresDinamico() bool
    +agregarDocumento(doc: DocumentoOficial) void
    +eliminarDocumento(idDocumento: String) void
  }

  class Intencion {
    -String idIntencion
    -String nombre
    -List~String~ palabrasClave
    -String categoria
    -String respuestaEstaticaDirecta
    +evaluarCoincidencia(texto: String) bool
    +obtenerRespuestaEstatica() String
  }

  class DocumentoOficial {
    -String idDocumento
    -String titulo
    -String rutaArchivoPDF
    -String hashChecksum
    -DateTime fechaCarga
    +extraerTexto() String
  }

  %% DOMAIN RELATIONSHIPS
  SesionChatTemporal "1" *-- "0..*" Mensaje : In-Memory Composition (FR07)
  SesionChatTemporal "1" --> "1" EstadoSesion : State (FR01)
  Mensaje "1" --> "1" RemitenteTipo : Sender
  MotorRAGService ..> SesionChatTemporal : Uses Session Context (FR06)
  MotorRAGService --> BaseConocimiento : Queries Knowledge / Fallback (FR02, NFR09)
  BaseConocimiento "1" o-- "0..*" Intencion : Aggregation (FR03, FR11)
  BaseConocimiento "1" o-- "0..*" DocumentoOficial : Aggregation (FR10, FR12)
  Administrador ..> BaseConocimiento : Manages & Indexes (FR09-FR12)
```
