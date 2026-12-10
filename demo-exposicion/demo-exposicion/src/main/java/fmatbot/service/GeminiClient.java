package fmatbot.service;

import fmatbot.util.Json;
import java.net.URI;
import java.net.http.*;
import java.time.Duration;
import java.util.*;
import java.util.regex.*;

/**
 * Adaptador opcional para la API de Google Gemini (demo de exposición).
 * Se activa solo si existe la variable de entorno FMAT_GEMINI_API_KEY.
 * Nunca envía el ID de sesión; solo la pregunta, los últimos turnos de la
 * conversación y los fragmentos oficiales de la base de conocimiento.
 * Si falla (sin internet, límite gratuito, clave inválida) devuelve vacío y
 * el sistema usa el respaldo por secciones.
 */
public final class GeminiClient {
    private static final Pattern TEXT = Pattern.compile("\"text\"\\s*:\\s*(\"(?:[^\"\\\\]|\\\\.)*\")");
    private final String apiKey, model, baseUrl;
    private final HttpClient http = HttpClient.newBuilder().version(HttpClient.Version.HTTP_1_1).connectTimeout(Duration.ofSeconds(10)).build();

    public GeminiClient(String apiKey, String model, String baseUrl) {
        this.apiKey = apiKey == null ? "" : apiKey.strip();
        this.model = model == null || model.isBlank() ? "gemini-flash-latest" : model.strip();
        this.baseUrl = baseUrl == null || baseUrl.isBlank() ? "https://generativelanguage.googleapis.com/v1beta" : baseUrl.strip();
    }

    public static GeminiClient fromEnv() {
        return new GeminiClient(System.getenv("FMAT_GEMINI_API_KEY"), System.getenv("FMAT_GEMINI_MODEL"), System.getenv("FMAT_GEMINI_URL"));
    }

    public boolean enabled() { return !apiKey.isEmpty(); }
    public String model() { return model; }

    /** Pensamiento mínimo para responder más rápido; se desactiva solo si el modelo no lo acepta. */
    private volatile boolean usarPensamientoBajo = !"no".equalsIgnoreCase(System.getenv("FMAT_GEMINI_THINKING"));

    /** Envía instrucciones de sistema + mensaje y devuelve el texto generado. */
    public Optional<String> generate(String system, String user) {
        if (!enabled()) return Optional.empty();
        long inicio = System.nanoTime();
        try {
            var res = enviar(system, user, usarPensamientoBajo);
            if (res.statusCode() == 400 && usarPensamientoBajo) {
                usarPensamientoBajo = false; // este modelo no acepta el ajuste de pensamiento
                res = enviar(system, user, false);
            }
            if (res.statusCode() != 200) {
                System.err.println("[Gemini] Error HTTP " + res.statusCode() + " - " + pista(res.statusCode()) + ". Se usa el respaldo por secciones.");
                return Optional.empty();
            }
            var out = new StringBuilder();
            var m = TEXT.matcher(res.body());
            while (m.find()) out.append(Json.parse("{\"v\":" + m.group(1) + "}").get("v"));
            String text = out.toString().strip();
            if (text.isEmpty()) { System.err.println("[Gemini] Respuesta vacia. Se usa el respaldo por secciones."); return Optional.empty(); }
            System.out.printf("[Gemini] Respondio en %.1f s%n", (System.nanoTime() - inicio) / 1e9);
            return Optional.of(text);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); return Optional.empty();
        } catch (Exception e) {
            System.err.println("[Gemini] Sin conexion (" + e.getClass().getSimpleName() + "). Se usa el respaldo por secciones.");
            return Optional.empty();
        }
    }

    private HttpResponse<String> enviar(String system, String user, boolean pensamientoBajo) throws Exception {
        String config = pensamientoBajo ? "{\"temperature\":0.3,\"thinkingConfig\":{\"thinkingLevel\":\"low\"}}" : "{\"temperature\":0.3}";
        String body = "{\"systemInstruction\":{\"parts\":[{\"text\":" + Json.quote(system) + "}]},"
                + "\"contents\":[{\"role\":\"user\",\"parts\":[{\"text\":" + Json.quote(user) + "}]}],"
                + "\"generationConfig\":" + config + "}";
        var req = HttpRequest.newBuilder(URI.create(baseUrl + "/models/" + model + ":generateContent"))
                .timeout(Duration.ofSeconds(45))
                .header("Content-Type", "application/json; charset=utf-8")
                .header("x-goog-api-key", apiKey)
                .POST(HttpRequest.BodyPublishers.ofString(body)).build();
        return http.send(req, HttpResponse.BodyHandlers.ofString());
    }

    private static String pista(int code) {
        return switch (code) {
            case 400 -> "solicitud invalida (revisa la clave o el modelo)";
            case 401, 403 -> "clave de API invalida o sin permiso";
            case 404 -> "modelo no encontrado: revisa FMAT_GEMINI_MODEL";
            case 429 -> "limite del plan gratuito alcanzado, espera un minuto";
            default -> "error del servicio de Google";
        };
    }
}
