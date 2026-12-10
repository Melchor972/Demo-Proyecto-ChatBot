# FMAT-Bot · Demo de exposición

Copia de `tercera-entrega` con mejoras para la demostración final. La entrega 3 original no se modificó.

## Cambios respecto a la entrega 3
- `index.html` y `admin.html`: se corrigió el JavaScript (saltos de línea dentro de cadenas impedían que el chat y el login funcionaran en el navegador).
- `GeminiClient` (nuevo): conexión opcional con la API de Google Gemini. Solo se activa con `FMAT_GEMINI_API_KEY`.
- `MotorRAGService`: recupera los documentos oficiales relacionados con la pregunta y pide a Gemini responder **solo** con esa información. Considera los últimos turnos de la conversación para preguntas de seguimiento.
- `BaseConocimiento`: los documentos se dividen en secciones (líneas que empiezan con `##`). Sin IA, el bot responde con la sección que corresponde a la pregunta (costo, tiempo de entrega, requisitos, página, etc.).
- Respaldo automático: si Gemini falla (sin internet, límite gratuito), se responde por secciones.
- Límite de texto por documento: 60 000 caracteres.
- `ProbarGemini`: diagnóstico rápido de la clave.
- Las pruebas originales (dominio, 6 HTTP, 21 finales) siguen pasando.

## Cómo arrancar
Doble clic en `INICIAR-DEMO.bat`, o en PowerShell dentro de esta carpeta:

```powershell
.\iniciar.ps1
```

La clave de Gemini se pide al arrancar y **no se guarda en ningún archivo**. Nunca la subas a GitHub.

Variables opcionales: `FMAT_GEMINI_MODEL` (por defecto `gemini-flash-latest`).

## Cómo escribir un documento de conocimiento
En el panel de admin elige tipo **Document** y escribe el texto con secciones:

```
## Cómo solicitarla
...
## Costo
...
## Tiempo de entrega
...
```
