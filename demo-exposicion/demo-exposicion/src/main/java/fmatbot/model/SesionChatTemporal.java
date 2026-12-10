package fmatbot.model;
import java.time.*;
import java.util.*;
public final class SesionChatTemporal {
    private final String idSesion = UUID.randomUUID().toString();
    private final Clock reloj;
    private final Instant fechaCreacion;
    private Instant ultimaActividad;
    private EstadoSesion estado = EstadoSesion.ACTIVA;
    private final List<Mensaje> historialEnMemoria = new ArrayList<>();
    public SesionChatTemporal(Clock reloj) {
        this.reloj = Objects.requireNonNull(reloj);
        fechaCreacion = ultimaActividad = reloj.instant();
    }
    public synchronized boolean validarInactividad30Min() {
        if (estado == EstadoSesion.ACTIVA && !reloj.instant().isBefore(ultimaActividad.plus(Duration.ofMinutes(30)))) {
            historialEnMemoria.clear(); estado = EstadoSesion.EXPIRED_30MIN;
        }
        return estado == EstadoSesion.EXPIRED_30MIN;
    }
    public synchronized void agregarMensaje(Mensaje m) {
        validarInactividad30Min();
        if (estado != EstadoSesion.ACTIVA) throw new IllegalStateException("Sesión no activa");
        historialEnMemoria.add(Objects.requireNonNull(m)); ultimaActividad = reloj.instant();
    }
    public synchronized void destruirSesionYMemoria() { historialEnMemoria.clear(); estado = EstadoSesion.DESTRUIDA; }
    public synchronized List<Mensaje> obtenerHistorial() { validarInactividad30Min(); return List.copyOf(historialEnMemoria); }
    public synchronized EstadoSesion getEstado() { validarInactividad30Min(); return estado; }
    public String getIdSesion() { return idSesion; }
    public Instant getFechaCreacion() { return fechaCreacion; }
}
