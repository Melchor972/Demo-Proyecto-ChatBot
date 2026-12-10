package fmatbot.service;

import fmatbot.model.*;
import fmatbot.repository.*;
import java.text.Normalizer;
import java.util.*;
import java.util.regex.Pattern;

/**
 * Búsqueda en la base de conocimiento oficial.
 * - Intenciones: respuesta fija por palabras clave (comportamiento de la entrega 3).
 * - Documentos: se dividen en secciones (líneas que empiezan con "#") y se elige
 *   la sección que mejor responde la pregunta, usando raíces de palabras para que
 *   "pago", "pagar" y "pagos" cuenten como la misma idea.
 */
public final class BaseConocimiento {
    private final KnowledgeRepository repo;
    public BaseConocimiento(KnowledgeRepository repo) { this.repo = repo; }

    public List<DocumentoOficial> todos() { return repo.list(); }

    public record Seccion(String titulo, String texto) {}
    public record Resultado(DocumentoOficial doc, double puntaje) {}

    private static final Set<String> VACIAS = Set.of("como", "cual", "cuales", "quiero", "para", "donde", "cuando", "sobre", "puedo",
            "necesito", "tengo", "esta", "esto", "dime", "informacion", "que", "los", "las", "una", "uno", "unos", "del", "por", "con",
            "mis", "mio", "favor", "podrias", "podria", "puedes", "hay", "sus", "ser", "son", "tiene", "hola", "gracias", "pero", "mas",
            "este", "esa", "ese", "eso", "les", "nos", "ustedes", "usted", "algo", "saber", "hacer", "hago", "seria", "the");

    static String normal(String s) {
        return Normalizer.normalize(s.toLowerCase(Locale.ROOT), Normalizer.Form.NFD).replaceAll("\\p{M}", "");
    }

    /** Términos de la entrega 3 (palabras completas de 4+ letras). */
    static Set<String> terms(String s) {
        var a = new HashSet<>(Arrays.asList(normal(s).split("[^a-z0-9]+")));
        a.removeIf(t -> t.length() < 4 || VACIAS.contains(t));
        return a;
    }

    private static final String[] TERMINACIONES = {"aciones", "acion", "mente", "iendo", "ando", "ados", "adas", "ado", "ada",
            "ar", "er", "ir", "as", "es", "os", "a", "e", "o", "s"};

    /** Raíz aproximada en español: quita una terminación común. */
    static String raiz(String w) {
        for (String t : TERMINACIONES) if (w.endsWith(t) && w.length() - t.length() >= 3) return w.substring(0, w.length() - t.length());
        return w;
    }

    static Set<String> raices(String s) {
        var out = new LinkedHashSet<String>();
        for (String t : normal(s).split("[^a-z0-9]+")) if (t.length() >= 3 && !VACIAS.contains(t)) out.add(raiz(t));
        return out;
    }

    /** Conceptos con sus sinónimos; el peso indica qué tan específico es el concepto. */
    private record Concepto(double peso, List<String> palabras) {}
    private static final List<Concepto> CONCEPTOS = List.of(
            new Concepto(1, List.of("tarda", "tardar", "tardan", "demora", "tiempo", "llega", "llegar", "dias", "listo", "lista")),
            new Concepto(1, List.of("cuesta", "costo", "precio", "cobran", "pesos", "vale")),
            new Concepto(1, List.of("pagar", "pago", "pagos", "banco", "bancaria", "ficha", "transferencia", "deposito")),
            new Concepto(1, List.of("pagina", "link", "enlace", "sitio", "portal", "url", "web", "liga", "plataforma", "sistema")),
            new Concepto(1, List.of("requisitos", "requisito", "necesito", "necesita", "papeles", "llevar", "ocupo")),
            new Concepto(1, List.of("horario", "abren", "abre", "cierran", "atienden", "atiende", "atencion", "hora")),
            new Concepto(1, List.of("ubicacion", "oficina", "edificio", "donde", "esta", "queda", "encuentra", "llego")),
            new Concepto(1, List.of("recoger", "recojo", "recogerla", "recibir", "entregan")),
            new Concepto(1, List.of("llenar", "lleno", "llenarlo", "llenado", "formulario", "campos", "campo")),
            new Concepto(1, List.of("contacto", "correo", "telefono", "llamar", "comunicarme")),
            new Concepto(1, List.of("tipos", "tipo", "clases", "diferencia", "cuales")),
            new Concepto(1, List.of("vigencia", "vence", "caduca", "valida", "dura")),
            new Concepto(0.5, List.of("solicitar", "solicito", "solicitarla", "solicitud", "pedir", "pido", "sacar", "obtener", "tramitar")));

    /** true si la pregunta pide un dato de trámite (costo, tiempo, requisitos...), útil para seguimientos. */
    public static boolean pideDatoDeTramite(String q) {
        String nq = normal(q);
        return CONCEPTOS.stream().filter(c -> c.peso() >= 1).anyMatch(c -> c.palabras().stream().anyMatch(w -> contiene(nq, w)));
    }

    private static boolean contiene(String textoNormal, String palabra) {
        return Pattern.compile("\\b" + palabra + "\\b").matcher(textoNormal).find();
    }

    static boolean coincide(String a, String b) {
        return a.equals(b) || (Math.min(a.length(), b.length()) >= 5 && (a.startsWith(b) || b.startsWith(a)));
    }

    static long coincidencias(Set<String> pregunta, Set<String> texto) {
        return pregunta.stream().filter(p -> texto.stream().anyMatch(t -> coincide(p, t))).count();
    }

    /** Búsqueda original de la entrega 3 (se conserva para intenciones y pruebas). */
    public Optional<DocumentoOficial> buscar(String q) {
        var query = terms(q);
        if (query.isEmpty()) return Optional.empty();
        DocumentoOficial best = null; double max = 0;
        for (var d : repo.list()) {
            var words = terms(d.titulo() + " " + d.claves() + " " + d.texto());
            long n = query.stream().filter(words::contains).count();
            double score = (double) n / query.size();
            if (d.tipo().equals("intencion") && new Intencion(d.titulo(), "administrada", Arrays.asList(d.claves().split(",")), d.texto()).evaluarCoincidencia(q)) score = 1.1;
            if (n > 0 && score > max) { best = d; max = score; }
        }
        return max >= 0.6 ? Optional.of(best) : Optional.empty();
    }

    /**
     * Documentos relacionados con la pregunta, del más al menos relevante.
     * Un documento cuenta si la pregunta menciona su tema (título o palabras clave)
     * o si comparte al menos la mitad de sus términos con el contenido.
     */
    public List<Resultado> relevantes(String q, int max) {
        var pregunta = raices(q);
        var out = new ArrayList<Resultado>();
        if (pregunta.isEmpty()) return out;
        for (var d : repo.list()) {
            long tema = coincidencias(pregunta, raices(d.titulo() + " " + d.claves().replace(',', ' ')));
            long contenido = coincidencias(pregunta, raices(d.texto()));
            double puntaje = 2.0 * tema + (double) contenido / pregunta.size();
            if (tema > 0 || (double) contenido / pregunta.size() >= 0.6) out.add(new Resultado(d, puntaje));
        }
        out.sort(Comparator.comparingDouble(Resultado::puntaje).reversed());
        return out.size() > max ? out.subList(0, max) : out;
    }

    /** Divide un documento en secciones usando las líneas que empiezan con "#". */
    public static List<Seccion> secciones(DocumentoOficial d) {
        var out = new ArrayList<Seccion>();
        String titulo = d.titulo(); var buf = new StringBuilder();
        for (String linea : d.texto().split("\\R")) {
            if (linea.strip().startsWith("#")) {
                if (!buf.toString().isBlank()) out.add(new Seccion(titulo, buf.toString().strip()));
                titulo = linea.strip().replaceFirst("^#+\\s*", ""); buf.setLength(0);
            } else buf.append(linea).append('\n');
        }
        if (!buf.toString().isBlank()) out.add(new Seccion(titulo, buf.toString().strip()));
        return out;
    }

    /**
     * Elige la sección que mejor responde. Primero detecta qué se pregunta (costo, tiempo,
     * requisitos, página...) y busca ese concepto en el título de la sección (vale 3) o en
     * su contenido (vale 1). Las palabras del tema del documento (p. ej. "constancia") se
     * ignoran porque aparecen en todas las secciones. En empate gana la sección que va primero.
     */
    public static Optional<Seccion> mejorSeccion(DocumentoOficial d, String q) {
        String nq = normal(q);
        var conceptos = CONCEPTOS.stream().filter(c -> c.palabras().stream().anyMatch(w -> contiene(nq, w))).toList();
        var tema = raices(d.titulo());
        var sueltas = new LinkedHashSet<>(raices(q));
        sueltas.removeIf(p -> tema.stream().anyMatch(t -> coincide(p, t))
                || CONCEPTOS.stream().anyMatch(c -> c.palabras().stream().anyMatch(w -> coincide(p, raiz(w)))));
        Seccion best = null; double max = 0;
        for (var s : secciones(d)) {
            boolean intro = s.titulo().equals(d.titulo()); // la introducción no compite por título
            String titulo = intro ? "" : normal(s.titulo()), texto = normal(s.texto());
            double p = 0;
            for (var c : conceptos) {
                if (c.palabras().stream().anyMatch(w -> contiene(titulo, w) || coincide(raiz(w), primeraRaiz(titulo, w)))) p += 3 * c.peso();
                else if (c.palabras().stream().anyMatch(w -> contiene(texto, w))) p += c.peso();
            }
            p += 1.5 * coincidencias(sueltas, raices(titulo)) + coincidencias(sueltas, raices(s.texto()));
            if (p > max) { best = s; max = p; }
        }
        return Optional.ofNullable(best);
    }

    /** Devuelve la raíz de la palabra del título que empieza como w (para "solicitarla" ~ "solicitar"). */
    private static String primeraRaiz(String tituloNormal, String w) {
        for (String t : tituloNormal.split("[^a-z0-9]+")) if (t.length() >= 5 && raiz(w).length() >= 5 && t.startsWith(raiz(w))) return raiz(w);
        return "";
    }
}
