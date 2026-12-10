package fmatbot.controller;
import com.sun.net.httpserver.*;import java.io.*;import java.time.Instant;import java.util.*;
public final class RateLimit implements HttpHandler {
 private final HttpHandler next;private final int max;private final Map<String,Integer> counts=new HashMap<>();private long minute=-1;
 public RateLimit(HttpHandler next,int max){this.next=next;this.max=max;}
 private synchronized boolean allowed(String ip){long now=Instant.now().getEpochSecond()/60;if(now!=minute){counts.clear();minute=now;}if(!counts.containsKey(ip)&&counts.size()>=10000)return false;return counts.merge(ip,1,Integer::sum)<=max;}
 public void handle(HttpExchange x)throws IOException{if(!allowed(x.getRemoteAddress().getAddress().getHostAddress())){try{ x.getResponseHeaders().set("Content-Type","application/json");x.getResponseHeaders().set("Retry-After","60");byte[] b="{\"error\":\"Demasiadas solicitudes\"}".getBytes(java.nio.charset.StandardCharsets.UTF_8);x.sendResponseHeaders(429,b.length);x.getResponseBody().write(b);}finally{x.close();}return;}next.handle(x);}
}
