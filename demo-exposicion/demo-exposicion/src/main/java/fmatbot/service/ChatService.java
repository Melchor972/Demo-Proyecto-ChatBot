package fmatbot.service;
import fmatbot.model.*;
import java.time.*;
import java.util.*;
import java.util.concurrent.*;
public final class ChatService implements AutoCloseable {
 private final Map<String,SesionChatTemporal> sessions = new ConcurrentHashMap<>();
 private final ScheduledExecutorService cleaner = Executors.newSingleThreadScheduledExecutor();
 private final MotorRAGService motor;
 public ChatService(){this(new fmatbot.repository.KnowledgeRepository(java.nio.file.Path.of("data/knowledge.properties")));}
 public ChatService(fmatbot.repository.KnowledgeRepository repo){motor=new MotorRAGService(new BaseConocimiento(repo));cleaner.scheduleAtFixedRate(this::purge,1,1,TimeUnit.SECONDS);}
 public synchronized String create(){ var s=new SesionChatTemporal(Clock.systemUTC()); sessions.put(s.getIdSesion(),s); return s.getIdSesion(); }
 private SesionChatTemporal active(String id){ var s=sessions.get(id); if(s==null || s.getEstado()!=EstadoSesion.ACTIVA) {sessions.remove(id); throw new NoSuchElementException("Sesión no activa");} return s; }
 public String ask(String id,String q){ if(q==null || q.isBlank() || q.length()>1000) throw new IllegalArgumentException("Pregunta de 1 a 1000 caracteres"); var s=active(id); synchronized(s){if(s.getEstado()!=EstadoSesion.ACTIVA)throw new NoSuchElementException();var previos=s.obtenerHistorial();s.agregarMensaje(new Mensaje(q,RemitenteTipo.USUARIO,List.of()));String a=motor.procesarConsulta(q,previos);s.agregarMensaje(new Mensaje(a,RemitenteTipo.BOT,List.of()));return a;} }
 public String estadoMotor(){ return motor.estado(); }
 public void end(String id){ var s=sessions.remove(id); if(s!=null)s.destruirSesionYMemoria(); }
 private synchronized void purge(){ sessions.entrySet().removeIf(e->e.getValue().getEstado()!=EstadoSesion.ACTIVA); }
 public synchronized void close(){ cleaner.shutdownNow(); sessions.values().forEach(SesionChatTemporal::destruirSesionYMemoria); sessions.clear(); }
}
