package fmatbot;
import fmatbot.model.*;
import java.time.*;
import java.util.*;
public class PruebaDominio {
    static class RelojPrueba extends Clock {
        Instant ahora = Instant.EPOCH;
        public Instant instant() { return ahora; }
        public ZoneId getZone() { return ZoneOffset.UTC; }
        public Clock withZone(ZoneId z) { return Clock.fixed(ahora,z); }
    }
    static void verificar(boolean ok) { if (!ok) throw new AssertionError("Prueba fallida"); }
    public static void main(String[] args) {
        RelojPrueba reloj = new RelojPrueba();
        SesionChatTemporal s = new SesionChatTemporal(reloj);
        s.agregarMensaje(new Mensaje("Pregunta de prueba", RemitenteTipo.USUARIO,List.of()));
        verificar(s.obtenerHistorial().size()==1);
        reloj.ahora = reloj.ahora.plusSeconds(1799);
        verificar(!s.validarInactividad30Min());
        reloj.ahora = reloj.ahora.plusSeconds(1);
        verificar(s.validarInactividad30Min() && s.obtenerHistorial().isEmpty());
        try { s.agregarMensaje(new Mensaje("x",RemitenteTipo.USUARIO,List.of())); throw new AssertionError(); } catch (IllegalStateException esperado) { }
        SesionChatTemporal otra = new SesionChatTemporal(reloj);
        otra.agregarMensaje(new Mensaje("x",RemitenteTipo.USUARIO,List.of())); otra.destruirSesionYMemoria();
        verificar(otra.obtenerHistorial().isEmpty() && otra.getEstado()==EstadoSesion.DESTRUIDA);
        Intencion i = new Intencion("Prueba","Ejemplo",List.of("constancia"),"Respuesta ficticia de prueba");
        verificar(i.evaluarCoincidencia("CONSTANCIA") && !i.evaluarCoincidencia("otro"));
        System.out.println("Pruebas de dominio correctas");
    }
}
