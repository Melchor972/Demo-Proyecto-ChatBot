package fmatbot.model;
import java.time.Instant;
import java.util.*;
public final class Mensaje {
    private final String idMensaje = UUID.randomUUID().toString();
    private final String contenidoTexto;
    private final Instant fechaHora = Instant.now();
    private final RemitenteTipo remitente;
    private final List<String> enlacesMarkdown;
    public Mensaje(String texto, RemitenteTipo remitente, List<String> enlaces) {
        this.contenidoTexto = Objects.requireNonNull(texto);
        this.remitente = Objects.requireNonNull(remitente);
        this.enlacesMarkdown = List.copyOf(enlaces);
    }
    public String getContenido() { return contenidoTexto; }
    public String getIdMensaje() { return idMensaje; }
    public Instant getFechaHora() { return fechaHora; }
    public RemitenteTipo getRemitente() { return remitente; }
    public List<String> getEnlacesMarkdown() { return enlacesMarkdown; }
}
