package fmatbot.repository;
import fmatbot.model.DocumentoOficial;
import java.nio.file.*;import java.io.*;import java.util.*;
public final class KnowledgeRepository {
 private final Path file; private final Map<String,DocumentoOficial> items=new LinkedHashMap<>();
 public KnowledgeRepository(Path file){this.file=file;try{if(Files.exists(file)){var p=new Properties();try(var in=Files.newInputStream(file)){p.load(in);}for(String id:p.stringPropertyNames()){if(id.endsWith(".titulo")){String k=id.substring(0,id.length()-7);items.put(k,new DocumentoOficial(k,p.getProperty(id),p.getProperty(k+".texto"),p.getProperty(k+".fuente"),p.getProperty(k+".tipo"),p.getProperty(k+".claves","")));}}}}catch(IOException e){throw new UncheckedIOException(e);}}
 public synchronized List<DocumentoOficial> list(){return List.copyOf(items.values());}
 public synchronized void put(DocumentoOficial d){var next=new LinkedHashMap<>(items);next.put(d.id(),d);save(next);}
 public synchronized void delete(String id){var next=new LinkedHashMap<>(items);if(next.remove(id)==null)throw new NoSuchElementException();save(next);}
 private void save(Map<String,DocumentoOficial> next){var p=new Properties();next.forEach((k,d)->{p.setProperty(k+".titulo",d.titulo());p.setProperty(k+".texto",d.texto());p.setProperty(k+".fuente",d.fuente());p.setProperty(k+".tipo",d.tipo());p.setProperty(k+".claves",d.claves());});try{Path dest=file.toAbsolutePath();Files.createDirectories(dest.getParent());Path tmp=Files.createTempFile(dest.getParent(),"knowledge-",".tmp");try{try(var out=Files.newOutputStream(tmp)){p.store(out,"FMAT-Bot: solo conocimiento, nunca conversaciones");}Files.move(tmp,dest,StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);}finally{Files.deleteIfExists(tmp);}items.clear();items.putAll(next);}catch(IOException e){throw new UncheckedIOException(e);}}
}
