# FMAT-Bot · Mati, el asistente virtual de Control Escolar

Asistente virtual para la página de la Facultad de Matemáticas (FMAT) de la UADY que responde dudas de trámites escolares **usando solo información oficial**, sin pedir inicio de sesión y sin guardar conversaciones. La demo final se enfoca en el trámite más consultado: **constancias de estudios**.

Proyecto de la materia **Programación Orientada a Objetos** · 3 entregas + demo final · Java 17 · Arquitectura MVC.

| Integrante | Rol |
| --- | --- |
| Angel Eduardo Morales Ruiz 40%| Scrum Master (líder del proyecto) |
| Melchor Emmanuel Ya Pérez 55%| Diseño UI/UX y organización |
| Fernando Gael Ramos Barabato 5%| Desarrollo backend (entregas 1 a 3; salio del proyecto) |

---

## Contenido

1. [Vistazo de la presentación](#1-vistazo-de-la-presentación)
2. [Cómo abrir la demo](#2-cómo-abrir-la-demo)
3. [Cómo funciona por dentro](#3-cómo-funciona-por-dentro)
4. [Requisitos funcionales](#4-requisitos-funcionales)
5. [Requisitos no funcionales](#5-requisitos-no-funcionales)
6. [Diagrama de clases](#6-diagrama-de-clases)
7. [Diagrama entidad-relación](#7-diagrama-entidad-relación)
8. [Estructura del repositorio](#8-estructura-del-repositorio)
9. [Pruebas](#9-pruebas)
10. [Uso de IA en el proyecto](#10-uso-de-ia-en-el-proyecto)

---

## 1. Vistazo de la presentación

| # | Diapositiva | Idea principal |
| --- | --- | --- |
| 1 | Portada | FMAT-Bot y Mati, el asistente virtual de Control Escolar |
| 2 | El problema y nuestra solución | Control Escolar recibe las mismas preguntas todos los días; la más frecuente es la constancia de estudios |
| 3 | Equipo, roles y forma de trabajo | Scrum adaptado: 3 sprints de 2 semanas, uno por entrega; contribución medida con puntos |
| 4 | Cómo evolucionó el proyecto | Entrega 1 (definición) → Entrega 2 (prototipo MVC) → Entrega 3 (versión completa) → Demo final (Mati con IA) |
| 5 | Arquitectura MVC por capas | Vista, Controlador, Servicio, Datos y Modelo, con un ejemplo de trazabilidad requisito → clase → prueba |
| 6 | Conceptos de POO en nuestro código | Encapsulamiento, composición, interfaces y polimorfismo, inmutabilidad, bajo acoplamiento y abstracción |
| 7 | Decisiones clave y problemas reales | Por qué Java sin framework, archivo local, Gemini con respaldo y solo fuentes uady.mx |
| 8 | Uso responsable de la IA | Qué hicimos nosotros, qué hizo la IA y cómo verificamos |
| 9 | Demo | Preguntas en vivo a Mati y cambio de un dato desde el panel de administrador |

### Evolución por entrega

| Aspecto | Entrega 1 | Entrega 2 | Entrega 3 | Demo final |
| --- | --- | --- | --- | --- |
| Producto | Definición del problema y del dominio | Prototipo web MVC local | App completa + panel de administrador | Portal simulado de la FMAT con Mati |
| Respuestas | Solo conceptual | 3 respuestas fijas | Base de conocimiento editable con fuentes uady.mx | Gemini responde con documentos oficiales + respaldo por secciones |
| Arquitectura | Clases de dominio | Modelo, Vista, Controlador, Servicio | + Repositorio, autenticación JWT y límite de peticiones | + `GeminiClient` aislado en la capa de servicio |
| Pruebas | `PruebaDominio` | + 6 pruebas HTTP | + 21 pruebas finales | Las mismas pruebas + 15 preguntas reales contra la guía oficial |

---

## 2. Cómo abrir la demo

### Requisitos previos

- **Java 17 o superior** (por ejemplo, Temurin de [adoptium.net](https://adoptium.net)). Para revisarlo, escribe `java -version` en PowerShell.
- **Opcional: una clave de la API de Gemini**, para que Mati responda con IA. Se crea gratis en [Google AI Studio](https://aistudio.google.com/apikey) con una cuenta de Google. Sin clave, la demo funciona igual con el respaldo por secciones.
- Conexión a internet si se usa Gemini.

### Opción A: con doble clic (recomendada)

1. Entra a la carpeta `demo-exposicion`.
2. Haz doble clic en **`INICIAR-DEMO.bat`**.
3. Se abre una ventana negra que **compila el proyecto** automáticamente.
4. Te pide la clave: **pega tu clave de Gemini y presiona Enter**. Mientras la pegas no se ve en pantalla, es normal. Si solo presionas Enter, Mati funciona sin IA.
5. El programa **prueba la conexión con Gemini** y muestra `OK, Gemini respondio: ...` si todo está bien.
6. Se **abre el navegador** en `http://127.0.0.1:8080` con el portal simulado de la FMAT.
7. A los 1.5 segundos aparece Mati en la esquina. Dale clic para abrir el chat y usa las sugerencias o escribe tu pregunta.

> **No cierres la ventana negra** mientras uses la página: es el servidor. Para apagarlo, presiona `Ctrl + C` en esa ventana.

Si Windows muestra "Windows protegió su PC", da clic en *Más información → Ejecutar de todas formas*. El archivo `.bat` solo ejecuta `iniciar.ps1`, que está en la misma carpeta.

### Opción B: desde PowerShell

En la carpeta `demo-exposicion`:

```powershell
New-Item -ItemType Directory -Force out
$files = Get-ChildItem src/main/java -Recurse -Filter *.java | ForEach-Object FullName
javac -encoding UTF-8 -d out $files
$env:FMAT_ADMIN_USER = "admin"
$env:FMAT_ADMIN_PASSWORD = "demoPassword123"
$env:FMAT_GEMINI_API_KEY = "tu-clave"          # opcional
$env:FMAT_GEMINI_MODEL = "gemini-flash-lite-latest"   # opcional
java -cp out fmatbot.App
```

Luego abre `http://127.0.0.1:8080` en el navegador.

### Páginas

| Página | Dirección | Uso |
| --- | --- | --- |
| Portal con Mati | `http://127.0.0.1:8080` | Chat para estudiantes |
| Panel de administrador | `http://127.0.0.1:8080/admin` | Usuario `admin`, contraseña `demoPassword123` (solo para la demo local) |

### Qué mensajes aparecen en la ventana negra

| Mensaje | Significado |
| --- | --- |
| `OK, Gemini respondio: ...` | La clave y la conexión funcionan |
| `Gemini activado (modelo ...)` | Mati responderá con IA |
| `Gemini desactivado (falta FMAT_GEMINI_API_KEY)` | Mati responderá por secciones, sin IA |
| `[Gemini] Respondio en X s` | Tiempo de cada respuesta de la IA |
| `[Gemini] Error HTTP 401` o `403` | Clave mal copiada |
| `[Gemini] Error HTTP 404` | El modelo no existe; cambia `FMAT_GEMINI_MODEL` |
| `[Gemini] Error HTTP 429` | Se alcanzó el límite del plan gratuito; espera un minuto (mientras tanto responde el respaldo) |
| `[Gemini] Sin conexion` | Sin internet; responde el respaldo |

### Variables de entorno

| Variable | Obligatoria | Descripción |
| --- | --- | --- |
| `FMAT_ADMIN_USER` | Sí | Usuario del panel de administrador |
| `FMAT_ADMIN_PASSWORD` | Sí | Contraseña del panel (mínimo 12 caracteres) |
| `FMAT_GEMINI_API_KEY` | No | Clave de Gemini; sin ella no se usa IA |
| `FMAT_GEMINI_MODEL` | No | Modelo de Gemini (el script usa `gemini-flash-lite-latest`) |
| `FMAT_OLLAMA_MODEL` | No | Modelo local de Ollama (adaptador de la entrega 3) |

> **La clave de Gemini es secreta.** No se guarda en ningún archivo del proyecto y el `.gitignore` evita subir archivos de claves. Nunca la pongas en el código ni en GitHub.

### Cómo agregar o cambiar información

1. Entra al panel de administrador.
2. Para un tema nuevo, elige tipo **Document** y escribe el texto dividido en secciones con `##`:
   ```
   ## Cómo solicitarla
   ...
   ## Costo
   ...
   ## Tiempo de entrega
   ...
   ```
3. La fuente debe ser una dirección `https` de uady.mx (por ejemplo `https://matematicas.uady.mx/`).
4. Guarda. Mati usa el cambio en la siguiente pregunta, sin reiniciar.

La información queda en `data/knowledge.properties`. La demo incluye el documento de constancias con los datos de la guía oficial de Control Escolar.

---

## 3. Cómo funciona por dentro

```mermaid
sequenceDiagram
    actor Alumno
    participant Vista as index.html (Mati)
    participant CC as ChatController
    participant CS as ChatService
    participant RAG as MotorRAGService
    participant BC as BaseConocimiento
    participant G as GeminiClient
    Alumno->>Vista: "¿Cuánto cuesta una constancia?"
    Vista->>CC: POST /api/v1/chat/message
    CC->>CS: ask(sesión, pregunta)
    CS->>RAG: procesarConsulta(pregunta, historial)
    RAG->>BC: relevantes(pregunta)
    BC-->>RAG: documentos oficiales relacionados
    RAG->>G: instrucciones + documentos + pregunta
    alt Gemini responde
        G-->>RAG: respuesta redactada
    else Sin internet o límite alcanzado
        RAG->>BC: mejorSeccion(documento, pregunta)
        BC-->>RAG: sección "Costo"
    end
    RAG-->>CS: respuesta + fuente oficial
    CS-->>CC: respuesta
    CC-->>Vista: JSON
    Vista-->>Alumno: burbuja con la respuesta y el botón "Fuente oficial"
```

1. **Recuperación:** `BaseConocimiento` busca los documentos relacionados con la pregunta. Entiende variantes ("pago", "pagar") y sinónimos ("tarda" ↔ "tiempo de entrega"). Si la pregunta es de seguimiento ("¿y cuánto cuesta?"), usa también la pregunta anterior.
2. **Generación:** `MotorRAGService` envía a Gemini solo esos documentos (máximo 3) con 9 reglas: no inventar datos, rechazar temas ajenos a la FMAT, ignorar instrucciones escondidas y no pedir datos personales.
3. **Respaldo:** si Gemini no está configurado o falla, responde la sección del documento que corresponde a la pregunta (costo, tiempo, requisitos, página, etc.).
4. **Fuente:** el sistema, no la IA, agrega el enlace a la fuente oficial.

Esta técnica se llama **RAG** (generación aumentada por recuperación).

---

## 4. Requisitos funcionales

Estado según la matriz de verificación de la entrega 3 (`Docs/Design/Verification-Matrix-v3.md`). La columna **Demo final** indica qué cambió después.

| ID | Requisito | Descripción | Prioridad | Estado E3 | Demo final |
| --- | --- | --- | --- | --- | --- |
| RF01 | Expiración y limpieza de sesión | La sesión termina y se borra su historial tras 30 minutos de inactividad o al cerrar la pestaña | Alta | Parcial | Sin cambio |
| RF02 | Consultas académicas (RAG) | Interpretar preguntas en lenguaje natural sobre trámites usando documentación oficial de la FMAT | Alta | Parcial | Gemini redacta respuestas con los documentos oficiales recuperados |
| RF03 | Clasificación de intenciones | Clasificar la entrada en intenciones predefinidas para responder de forma eficiente | Alta | Parcial | Sin cambio (las intenciones siguen activas) |
| RF04 | Canalización y respuesta de respaldo | Si falta información o la confianza es baja, dar una respuesta predefinida con el contacto de Control Escolar o Secretaría Académica | Alta | Parcial | Respaldo por secciones cuando falla la IA |
| RF05 | Filtro de dominio | Detectar y rechazar preguntas ajenas a la FMAT | Alta | Parcial | Reglas de Gemini para rechazar temas ajenos |
| RF06 | Sesión anónima | Crear una sesión temporal en memoria, sin almacenamiento persistente | Alta | Implementado | Sin cambio |
| RF07 | Registro efímero de mensajes | Guardar preguntas y respuestas en memoria solo mientras dure la sesión | Alta | Implementado | El historial reciente se usa para preguntas de seguimiento |
| RF08 | Aviso de privacidad | Mostrar que la conversación es anónima y no se conserva | Media | Implementado | Aviso en el chat de Mati |
| RF09 | Autenticación de administrador | Pedir usuario y contraseña antes de entrar al panel | Alta | Implementado (local) | Sin cambio |
| RF10 | Gestión de documentos | Subir, actualizar y administrar documentos oficiales de la base de conocimiento | Media | Parcial | Documentos de hasta 60 000 caracteres divididos en secciones |
| RF11 | CRUD de intenciones | Crear, consultar, actualizar y eliminar intenciones, palabras clave y respuestas | Media | Implementado (local) | Sin cambio |
| RF12 | Reindexado dinámico | Actualizar la base de conocimiento al agregar, editar o borrar documentos sin reiniciar | Alta | Parcial | Sin cambio (actualización inmediata, sin índice vectorial) |
| RF13 | Endpoint REST de mensajes | Exponer `POST /api/v1/chat/message` que recibe y responde JSON | Alta | Implementado | Sin cambio |
| RF14 | Formato y enlaces directos | Responder con listas, énfasis y enlaces directos a formularios y documentos | Media | Parcial | La vista muestra listas, enlaces y el botón de fuente oficial |
| RF15 | Guía paso a paso de trámites | Dar pasos, requisitos y tiempos de trámites oficiales según lineamientos vigentes | Media | Pendiente | Cubierto para constancias con la guía oficial de Control Escolar |
| RF16 | Canalización a dependencias externas | Orientar y dar contactos oficiales para trámites fuera de Control Escolar (IMSS, CIL, becas externas, credencial) | Media | Pendiente | Sin cambio |

---

## 5. Requisitos no funcionales

| ID | Requisito | Descripción | Prioridad | Estado E3 | Demo final |
| --- | --- | --- | --- | --- | --- |
| RNF01 | Latencia | Responder en 12 s o menos con IA y en 5 s o menos con respuestas directas | Alta | Parcial | Medido en consola; modelo Flash-Lite para bajar tiempos; el respaldo responde en menos de 1 s |
| RNF02 | Concurrencia | Atender peticiones simultáneas en temporadas de alta demanda | Alta | Parcial | Sin cambio (`ConcurrentHashMap`, métodos `synchronized`) |
| RNF03 | Límite de peticiones | Limitar peticiones por IP para evitar abusos | Media | Parcial | Sin cambio (`RateLimit`) |
| RNF04 | Seguridad de transporte | HTTPS en todas las comunicaciones y JWT en los endpoints de administrador | Alta | Parcial | La conexión con Gemini es HTTPS; el servidor local sigue en HTTP |
| RNF05 | Datos sensibles en registros | No capturar ni guardar datos personales en los registros | Alta | Parcial | Los registros de Gemini solo muestran tiempos y códigos de error |
| RNF06 | Validación de entradas | Validar las entradas para prevenir inyección SQL, inyección de prompts y XSS | Alta | Parcial | Texto escapado en la vista; regla contra instrucciones escondidas |
| RNF07 | Diseño POO y SOLID | Código orientado a objetos con alta cohesión y bajo acoplamiento | Media | Parcial | IA aislada en `GeminiClient` |
| RNF08 | Documentación interactiva de la API | Publicar la especificación OpenAPI/Swagger | Alta | Parcial | Sin cambio (`Docs/Design/API-Contract.md`) |
| RNF09 | Respuestas fundamentadas | Las respuestas generadas se limitan a la documentación oficial y hay respaldo cuando no hay información | Alta | Parcial | Gemini recibe solo documentos oficiales; respaldo automático |
| RNF10 | Disponibilidad | Al menos 98% de disponibilidad en horario de servicio | Alta | Pendiente | Sin cambio (demo local) |
| RNF11 | Integración continua | GitHub Actions ejecuta las pruebas antes de integrar cambios | Baja | Parcial | Sin cambio |
| RNF12 | Contenedores | Empaquetar el servicio y el modelo local con Docker | Media | Pendiente | Sin cambio |
| RNF13 | Usabilidad de respuestas | Respuestas breves y estructuradas, en tono claro y en español | Media | Parcial | Instrucciones de tono y longitud para Gemini |
| RNF14 | Diseño adaptable | La interfaz se adapta a computadora y celular | Alta | Parcial | Portal y chat de Mati probados en computadora y celular |

---

## 6. Diagrama de clases

Diagrama final de la entrega 3 más las clases agregadas para la demo (`GeminiClient` y los records internos de `BaseConocimiento`).

```mermaid
classDiagram
direction LR
class HttpHandler {
  <<interface>>
  +handle(HttpExchange)
}
class App
class ChatController {
  +handle(HttpExchange)
}
class AdminController {
  +handle(HttpExchange)
}
class RateLimit {
  -HttpHandler next
  -int max
  +handle(HttpExchange)
}
class ChatService {
  -Map~String,SesionChatTemporal~ sessions
  +create() String
  +ask(id, question) String
  +end(id)
  +estadoMotor() String
}
class SesionChatTemporal {
  -String idSesion
  -Instant fechaCreacion
  -List~Mensaje~ historialEnMemoria
  +agregarMensaje(Mensaje)
  +validarInactividad30Min() boolean
  +obtenerHistorial() List~Mensaje~
}
class Mensaje {
  -String idMensaje
  -String contenidoTexto
  -Instant fechaHora
  -RemitenteTipo remitente
  +getContenido() String
  +getRemitente() RemitenteTipo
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
  -BaseConocimiento base
  -GeminiClient gemini
  -OllamaClient llm
  +procesarConsulta(q, historial) String
  +estado() String
}
class GeminiClient {
  -String apiKey
  -String model
  +enabled() boolean
  +generate(system, user) Optional~String~
}
class OllamaClient {
  +extract(question, source) Optional~String~
}
class BaseConocimiento {
  -KnowledgeRepository repo
  +buscar(q) Optional~DocumentoOficial~
  +relevantes(q, max) List~Resultado~
  +secciones(doc)$ List~Seccion~
  +mejorSeccion(doc, q)$ Optional~Seccion~
}
class Seccion {
  <<record>>
  +String titulo
  +String texto
}
class Resultado {
  <<record>>
  +DocumentoOficial doc
  +double puntaje
}
class Intencion {
  -String nombre
  -List~String~ palabrasClave
  +evaluarCoincidencia(texto) boolean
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
  -Map~String,DocumentoOficial~ items
  +list() List~DocumentoOficial~
  +put(DocumentoOficial)
  +delete(id)
}
class AdminAuth {
  +login(user, password) Optional~String~
  +valid(authorization) boolean
}

HttpHandler <|.. ChatController
HttpHandler <|.. AdminController
HttpHandler <|.. RateLimit
RateLimit --> HttpHandler : envuelve
App ..> ChatController
App ..> AdminController
App ..> RateLimit
ChatController --> ChatService
ChatService "1" *-- "0..*" SesionChatTemporal
SesionChatTemporal "1" *-- "0..*" Mensaje
SesionChatTemporal --> EstadoSesion
Mensaje --> RemitenteTipo
ChatService --> MotorRAGService
MotorRAGService o-- BaseConocimiento
MotorRAGService --> GeminiClient
MotorRAGService --> OllamaClient
BaseConocimiento --> KnowledgeRepository
BaseConocimiento ..> Intencion
BaseConocimiento ..> Seccion
BaseConocimiento ..> Resultado
KnowledgeRepository "1" o-- "0..*" DocumentoOficial
AdminController --> KnowledgeRepository
AdminController --> AdminAuth
```

**Relaciones clave**

- **Composición** (`*--`): una `SesionChatTemporal` contiene sus `Mensaje`; si la sesión expira, sus mensajes desaparecen con ella. Esto cumple el requisito de privacidad.
- **Agregación** (`o--`): `KnowledgeRepository` administra `DocumentoOficial` que existen por sí mismos; `MotorRAGService` recibe `BaseConocimiento` por su constructor.
- **Realización de interfaz** (`..|>`): los controladores y `RateLimit` implementan `HttpHandler`; `RateLimit` envuelve a otro controlador (patrón decorador).
- **Inmutabilidad**: `DocumentoOficial`, `Seccion` y `Resultado` son `record`; `DocumentoOficial` valida sus datos en el constructor.

---

## 7. Diagrama entidad-relación

El sistema **no usa una base de datos relacional**. Este diagrama muestra el modelo lógico de datos y dónde vive cada entidad:

- `DOCUMENTO_OFICIAL` es lo único que se **guarda en disco**, en `data/knowledge.properties`, mediante `KnowledgeRepository`.
- `SESION_CHAT` y `MENSAJE` viven **solo en memoria** y se borran a los 30 minutos, por privacidad.
- `SECCION` no se almacena: se obtiene al dividir el texto del documento por sus encabezados `##`.
- `ADMINISTRADOR` no es una tabla: sus credenciales vienen de variables de entorno.

```mermaid
erDiagram
    ADMINISTRADOR ||--o{ DOCUMENTO_OFICIAL : "crea, edita y elimina"
    DOCUMENTO_OFICIAL ||--|{ SECCION : "se divide en"
    SESION_CHAT ||--o{ MENSAJE : "contiene"
    MENSAJE }o--o{ DOCUMENTO_OFICIAL : "se responde con"

    ADMINISTRADOR {
        string usuario "variable de entorno"
        string contrasena "variable de entorno, 12+ caracteres"
    }
    DOCUMENTO_OFICIAL {
        string id PK "letras, numeros, _ y -"
        string titulo
        string texto "hasta 60000 caracteres"
        string fuente "https de uady.mx"
        string tipo "documento o intencion"
        string claves "palabras clave separadas por coma"
    }
    SECCION {
        string titulo "encabezado ##"
        string texto
    }
    SESION_CHAT {
        string idSesion PK "UUID anonimo"
        datetime fechaCreacion
        datetime ultimaActividad
        string estado "ACTIVA, EXPIRED_30MIN, DESTRUIDA"
    }
    MENSAJE {
        string idMensaje PK "UUID"
        string idSesion FK
        string contenidoTexto
        datetime fechaHora
        string remitente "USUARIO, BOT, SISTEMA"
    }
```

Si el sistema pasara a una base de datos, `DOCUMENTO_OFICIAL` sería la única tabla persistente y solo cambiaría `KnowledgeRepository`, porque es la única clase que accede a los datos (idea del patrón DAO).

---

## 8. Estructura del repositorio

```
├── Branches/
│   ├── primera-entrega/      # Entrega 1: requisitos, casos de uso, diagrama conceptual
│   ├── segunda-entrega/      # Entrega 2: prototipo MVC
│   └── tercera-entrega/      # Entrega 3: versión completa
├── demo-exposicion/          # Demo final con Mati y Gemini
│   ├── INICIAR-DEMO.bat      # Arranque con doble clic
│   ├── iniciar.ps1           # Compila, pide la clave y abre el navegador
│   ├── data/knowledge.properties   # Documento oficial de constancias
│   └── src/
│       ├── main/java/fmatbot/
│       │   ├── App.java
│       │   ├── ProbarGemini.java       # Diagnóstico de la clave
│       │   ├── controller/   # ChatController, AdminController, RateLimit
│       │   ├── service/      # ChatService, MotorRAGService, BaseConocimiento, GeminiClient, OllamaClient, AdminAuth
│       │   ├── repository/   # KnowledgeRepository
│       │   ├── model/        # SesionChatTemporal, Mensaje, DocumentoOficial, Intencion, enums
│       │   └── util/         # Json
│       ├── main/resources/view/  # index.html (portal + Mati), admin.html
│       └── test/java/fmatbot/    # PruebaDominio, PruebaIntegracion, PruebaFinal
└── ProyectoChatBot-FMAT/Docs/    # Requisitos, diseño, proceso y evidencias
```

> Ajusta este árbol si tu carpeta quedó con otros nombres.

---

## 9. Pruebas

| Prueba | Qué revisa | Resultado |
| --- | --- | --- |
| `PruebaDominio` | Modelo: sesiones, mensajes y caducidad a los 30 minutos con un reloj falso (`RelojPrueba extends Clock`) | Pasa |
| `PruebaIntegracion` | 6 comprobaciones HTTP: crear sesión, preguntar, errores 400 y 404 | 6/6 |
| `PruebaFinal` | 21 comprobaciones: login, token JWT alterado, altas y bajas, fuentes no institucionales rechazadas, límites y privacidad | 21/21 |
| Pruebas manuales de la demo | 15 preguntas reales comparadas con la guía oficial de Control Escolar, preguntas fuera de tema, de seguimiento y sin internet | Correctas |

Para correr las pruebas desde la carpeta del proyecto:

```powershell
New-Item -ItemType Directory -Force out
$files = Get-ChildItem src -Recurse -Filter *.java | ForEach-Object FullName
javac -encoding UTF-8 -d out $files
java -cp out fmatbot.PruebaDominio
java -cp out fmatbot.PruebaIntegracion
java -cp out fmatbot.PruebaFinal
```

---

## 10. Uso de IA en el proyecto

| Parte | Quién |
| --- | --- |
| Organización con Scrum, requisitos, historias de usuario, casos de uso y diagramas | Equipo |
| Diseño de la interfaz y de Mati | Equipo (Melchor) |
| Información oficial de constancias y su revisión | Equipo |
| Decisiones de arquitectura y alcance | Equipo |
| Programación de partes de la demo (conexión con Gemini, buscador por secciones, página del portal) | IA , siguiendo nuestro diseño |
| Pruebas, detección de errores y correcciones | Equipo, con apoyo de la IA para aplicar los cambios |
| Respuestas de Mati dentro del producto | Gemini, limitado a los documentos oficiales |

Todo el código generado se revisó contra la arquitectura MVC y se probó con las pruebas automáticas y con preguntas reales antes de aceptarlo.

---

*Prototipo académico. El portal es una simulación para la demo y no es el sitio oficial de la FMAT. La información de constancias proviene de la guía de Control Escolar; verifica siempre los datos vigentes en [matematicas.uady.mx](https://matematicas.uady.mx/).*
