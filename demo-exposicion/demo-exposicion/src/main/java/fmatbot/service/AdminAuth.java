package fmatbot.service;
import java.security.*;import javax.crypto.Mac;import javax.crypto.spec.SecretKeySpec;import java.nio.charset.StandardCharsets;import java.util.*;import java.time.Instant;import fmatbot.util.Json;
public final class AdminAuth {
 private final String user,password;private final byte[] secret;
 public AdminAuth(String user,String password){this.user=user;this.password=password;secret=new byte[32];new SecureRandom().nextBytes(secret);}
 private static String enc(byte[] b){return Base64.getUrlEncoder().withoutPadding().encodeToString(b);}private static String enc(String s){return enc(s.getBytes(StandardCharsets.UTF_8));}
 private String sign(String s){try{var m=Mac.getInstance("HmacSHA256");m.init(new SecretKeySpec(secret,"HmacSHA256"));return enc(m.doFinal(s.getBytes(StandardCharsets.UTF_8)));}catch(GeneralSecurityException e){throw new IllegalStateException(e);}}
 public Optional<String> login(String u,String p){if(password==null||password.length()<12||!Objects.equals(user,u)||p==null||!MessageDigest.isEqual(password.getBytes(StandardCharsets.UTF_8),p.getBytes(StandardCharsets.UTF_8)))return Optional.empty();String base=enc("{\"alg\":\"HS256\",\"typ\":\"JWT\"}")+"."+enc("{\"sub\":"+Json.quote(user)+",\"exp\":"+(Instant.now().getEpochSecond()+1800)+"}");return Optional.of(base+"."+sign(base));}
 public boolean valid(String authorization){try{if(authorization==null||!authorization.startsWith("Bearer "))return false;String[] a=authorization.substring(7).split("\\.",-1);if(a.length!=3||!MessageDigest.isEqual(sign(a[0]+"."+a[1]).getBytes(StandardCharsets.UTF_8),a[2].getBytes(StandardCharsets.UTF_8)))return false;String payload=new String(Base64.getUrlDecoder().decode(a[1]),StandardCharsets.UTF_8);int start=payload.lastIndexOf(",\"exp\":")+7;return start>=7&&Long.parseLong(payload.substring(start,payload.length()-1))>Instant.now().getEpochSecond();}catch(RuntimeException e){return false;}}
}
