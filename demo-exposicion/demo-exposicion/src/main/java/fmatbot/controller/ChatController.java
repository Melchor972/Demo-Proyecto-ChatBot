package fmatbot.controller;
import com.sun.net.httpserver.*;
import fmatbot.service.ChatService;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
public final class ChatController implements HttpHandler {
 private final ChatService service;
 public ChatController(ChatService service){this.service=service;}
 private static String json(String s){return fmatbot.util.Json.quote(s);}
 private static void send(HttpExchange x,int status,String body)throws IOException{ byte[] b=body.getBytes(StandardCharsets.UTF_8); x.getResponseHeaders().set("Content-Type","application/json; charset=utf-8"); x.getResponseHeaders().set("Cache-Control","no-store"); x.sendResponseHeaders(status,b.length); try(var o=x.getResponseBody()){o.write(b);} }
 public void handle(HttpExchange x)throws IOException{ try{
 if(!x.getRequestMethod().equals("POST")){send(x,405,"{\"error\":\"Método no permitido\"}");return;}
 String path=x.getRequestURI().getPath(); String id=Objects.toString(x.getRequestHeaders().getFirst("X-Session-Id"),"");
 if(path.equals("/api/v1/chat/session")){send(x,201,"{\"sessionId\":"+json(service.create())+"}");}
 else if(path.equals("/api/v1/chat/end")){service.end(id);send(x,200,"{\"closed\":true}");}
 else if(path.equals("/api/v1/chat/message")){byte[] b=x.getRequestBody().readNBytes(4001); if(b.length>4000)throw new IllegalArgumentException(); if(!Objects.toString(x.getRequestHeaders().getFirst("Content-Type"),"").toLowerCase(Locale.ROOT).startsWith("application/json")){send(x,415,"{\"error\":\"Se requiere JSON\"}");return;} String q=fmatbot.util.Json.parse(new String(b,StandardCharsets.UTF_8)).get("question");send(x,200,"{\"answer\":"+json(service.ask(id,q))+"}");}
 else send(x,404,"{\"error\":\"Ruta desconocida\"}");
 }catch(NoSuchElementException e){send(x,404,"{\"error\":\"Sesión no activa\"}");}catch(IllegalArgumentException e){send(x,400,"{\"error\":\"Pregunta inválida\"}");}finally{x.close();}}
}
