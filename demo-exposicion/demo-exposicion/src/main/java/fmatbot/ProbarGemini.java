package fmatbot;

import fmatbot.service.GeminiClient;

/** Diagnóstico rápido: java -cp out fmatbot.ProbarGemini */
public final class ProbarGemini {
    public static void main(String[] args) {
        var g = GeminiClient.fromEnv();
        if (!g.enabled()) {
            System.out.println("No encontre la clave. Antes de este comando escribe:  $env:FMAT_GEMINI_API_KEY = \"tu-clave\"");
            return;
        }
        System.out.println("Probando Gemini con el modelo " + g.model() + " ...");
        var r = g.generate("Responde en español en una sola oración.", "Saluda a los alumnos de la FMAT.");
        System.out.println(r.map(t -> "OK, Gemini respondio: " + t).orElse("Gemini no respondio. Revisa el mensaje [Gemini] de arriba."));
    }
}
