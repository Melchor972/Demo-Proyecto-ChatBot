package fmatbot.model;
import java.util.*;
public final class Intencion {
    private final String idIntencion = UUID.randomUUID().toString();
    private final String nombre, categoria, respuestaEstaticaDirecta;
    private final List<String> palabrasClave;
    public Intencion(String nombre, String categoria, List<String> claves, String respuesta) {
        this.nombre = Objects.requireNonNull(nombre); this.categoria = Objects.requireNonNull(categoria);
        palabrasClave = List.copyOf(claves); respuestaEstaticaDirecta = Objects.requireNonNull(respuesta);
    }
    public boolean evaluarCoincidencia(String texto) {
        String normal = texto.toLowerCase(Locale.ROOT);
        return palabrasClave.stream().filter(k -> !k.isBlank()).anyMatch(k -> normal.contains(k.toLowerCase(Locale.ROOT)));
    }
    public String obtenerRespuestaEstatica() { return respuestaEstaticaDirecta; }
    public String getIdIntencion() { return idIntencion; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
}
