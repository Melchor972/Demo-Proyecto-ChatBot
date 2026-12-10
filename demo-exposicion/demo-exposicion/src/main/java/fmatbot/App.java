package fmatbot;
import com.sun.net.httpserver.HttpServer;
import fmatbot.controller.ChatController;
import fmatbot.service.ChatService;
import java.net.*;
import java.nio.file.*;
public final class App {
 public static void main(String[] args)throws Exception{
 var repo=new fmatbot.repository.KnowledgeRepository(Path.of("data/knowledge.properties")); var service=new ChatService(repo); var server=HttpServer.create(new InetSocketAddress("127.0.0.1",8080),0);
 server.createContext("/api/v1/chat/",new fmatbot.controller.RateLimit(new ChatController(service),60));
 server.createContext("/api/v1/admin/",new fmatbot.controller.RateLimit(new fmatbot.controller.AdminController(new fmatbot.service.AdminAuth(System.getenv().getOrDefault("FMAT_ADMIN_USER","admin"),System.getenv("FMAT_ADMIN_PASSWORD")),repo),20));
 server.createContext("/",x->{try{if(!java.util.Set.of("/","/admin").contains(x.getRequestURI().getPath())){x.sendResponseHeaders(404,-1);return;} byte[] b=Files.readAllBytes(Path.of(x.getRequestURI().getPath().equals("/admin")?"src/main/resources/view/admin.html":"src/main/resources/view/index.html"));x.getResponseHeaders().set("Content-Type","text/html; charset=utf-8");x.sendResponseHeaders(200,b.length);x.getResponseBody().write(b);}finally{x.close();}});
 var workers=java.util.concurrent.Executors.newFixedThreadPool(8);server.setExecutor(workers);
 Runtime.getRuntime().addShutdownHook(new Thread(()->{server.stop(0);workers.shutdownNow();service.close();})); server.start();System.out.println("FMAT-Bot listo en http://127.0.0.1:8080");System.out.println(service.estadoMotor());
 }
}
