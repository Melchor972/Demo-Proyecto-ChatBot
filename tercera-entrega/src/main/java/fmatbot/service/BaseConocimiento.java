package fmatbot.service;
import fmatbot.model.*;import fmatbot.repository.*;import java.util.*;import java.text.Normalizer;
public final class BaseConocimiento {
 private final KnowledgeRepository repo;
 public BaseConocimiento(KnowledgeRepository repo){this.repo=repo;}
 static Set<String> terms(String s){var a=new HashSet<>(Arrays.asList(Normalizer.normalize(s.toLowerCase(Locale.ROOT),Normalizer.Form.NFD).replaceAll("\\p{M}","").split("[^a-z0-9]+")));a.removeIf(t->t.length()<4||Set.of("como","cual","cuales","quiero","para","donde","cuando","sobre","puedo","necesito","tengo","esta","esto","dime","informacion").contains(t));return a;}
 public Optional<DocumentoOficial> buscar(String q){var query=terms(q);if(query.isEmpty())return Optional.empty();DocumentoOficial best=null;double max=0;for(var d:repo.list()){var words=terms(d.titulo()+" "+d.claves()+" "+d.texto());long n=query.stream().filter(words::contains).count();double score=(double)n/query.size();if(d.tipo().equals("intencion")&&new Intencion(d.titulo(),"administrada",Arrays.asList(d.claves().split(",")),d.texto()).evaluarCoincidencia(q))score=1.1;if(n>0&&score>max){best=d;max=score;}}return max>=0.6?Optional.of(best):Optional.empty();}
}
