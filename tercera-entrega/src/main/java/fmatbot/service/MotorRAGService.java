package fmatbot.service;
import java.util.*;
public final class MotorRAGService {
 private final BaseConocimiento base;
 private final OllamaClient llm=new OllamaClient(System.getenv("FMAT_OLLAMA_MODEL"));
 public MotorRAGService(BaseConocimiento base){this.base=base;}
 public String procesarConsulta(String q){return base.buscar(q).map(d->(d.tipo().equals("documento")?llm.extract(q,d.texto()).orElse(d.texto()):d.texto())+"\n\nFuente: "+d.fuente()).orElse("No cuento con información verificada para esa consulta. Consulta Control Escolar o el portal institucional de la UADY: https://www.uady.mx/");}
}
