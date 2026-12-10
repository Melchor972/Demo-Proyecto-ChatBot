package fmatbot;
import fmatbot.service.ChatService;
import fmatbot.controller.ChatController;
import com.sun.net.httpserver.HttpServer;
import java.net.*;import java.net.http.*;
public class PruebaIntegracion {
 public static void main(String[] args)throws Exception{try(var s=new ChatService(new fmatbot.repository.KnowledgeRepository(java.nio.file.Files.createTempDirectory("fmatbot-integration-").resolve("empty.properties")))){
 var server=HttpServer.create(new InetSocketAddress("127.0.0.1",0),0);server.createContext("/api/v1/chat/",new ChatController(s));server.start();try{
 var c=HttpClient.newHttpClient();String base="http://127.0.0.1:"+server.getAddress().getPort()+"/api/v1/chat/";
 var created=c.send(HttpRequest.newBuilder(URI.create(base+"session")).POST(HttpRequest.BodyPublishers.noBody()).build(),HttpResponse.BodyHandlers.ofString());check(created.statusCode()==201);String id=created.body().split("\"")[3];
 check(post(c,base+"message",id,"constancia").body().contains("Control Escolar"));check(post(c,base+"message",id,"fútbol").body().contains("No cuento"));check(post(c,base+"message",id," ").statusCode()==400);check(post(c,base+"end",id,"").statusCode()==200);check(post(c,base+"message",id,"becas").statusCode()==404);System.out.println("Integración HTTP: 6 comprobaciones correctas");
 }finally{server.stop(0);}}}
 static HttpResponse<String> post(HttpClient c,String url,String id,String body)throws Exception{return c.send(HttpRequest.newBuilder(URI.create(url)).header("X-Session-Id",id).header("Content-Type","application/json").POST(HttpRequest.BodyPublishers.ofString(fmatbot.util.Json.object(java.util.Map.of("question",body)))).build(),HttpResponse.BodyHandlers.ofString());}static void check(boolean b){if(!b)throw new AssertionError();}
}
