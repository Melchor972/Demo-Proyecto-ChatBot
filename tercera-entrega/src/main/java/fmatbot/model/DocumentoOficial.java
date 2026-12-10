package fmatbot.model;
import java.net.URI;
public record DocumentoOficial(String id,String titulo,String texto,String fuente,String tipo,String claves){
 public DocumentoOficial {if(!id.matches("[a-zA-Z0-9_-]{1,80}")||titulo.isBlank()||texto.isBlank()||texto.length()>20000||!tipo.matches("documento|intencion"))throw new IllegalArgumentException("Datos inválidos");URI u=URI.create(fuente);if(!"https".equals(u.getScheme())||u.getHost()==null||u.getUserInfo()!=null||!(u.getHost().equals("uady.mx")||u.getHost().endsWith(".uady.mx")))throw new IllegalArgumentException("Se requiere URL HTTPS institucional UADY");if(tipo.equals("intencion")&&claves.isBlank())throw new IllegalArgumentException("Claves requeridas");}
}
