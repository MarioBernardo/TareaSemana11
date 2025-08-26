package mbernardoc.uea.tareasemana11;

import java.util.Map;

/**
 * Traductor
 * Provee metodos para traducir frases y agregar nuevas palabras.
 * Internamente usa un diccionario bidireccional (en->es y es->en).
 */
public class Traductor {
    private Map<String, String> diccionario;

    public Traductor() {
        diccionario = Diccionario.cargarBaseBidireccional();
    }

    /**
     * Traduce una frase completa palabra por palabra.
     * Conserva signos de puntuacion basicos.
     * Solo traduce si la palabra existe en el diccionario.
     */
    public String traducir(String frase) {
        String[] tokens = frase.split(" ");
        StringBuilder out = new StringBuilder();

        for (String token : tokens) {
            // extrae puntuacion inicial y final (simple)
            String leading = token.replaceAll("^([,.;:!?]+).*", "$1");
            if (!token.matches("^[,.;:!?].*")) leading = "";
            String trailing = token.replaceAll(".*([,.;:!?]+)$", "$1");
            if (!token.matches(".*[,.;:!?]+$")) trailing = "";

            // palabra limpia para buscar
            String limpia = token.toLowerCase().replaceAll("^[,.;:!?]+|[,.;:!?]+$", "");

            String reemplazo = diccionario.getOrDefault(limpia, null);
            if (reemplazo == null) {
                // no existe -> deja el token original
                out.append(token);
            } else {
                out.append(leading).append(reemplazo).append(trailing);
            }
            out.append(" ");
        }
        return out.toString().trim();
    }

    /**
     * Agrega una pareja ingles-espanol al diccionario.
     * Se guardan ambas direcciones: en->es y es->en.
     */
    public void agregarPalabra(String ingles, String espanol) {
        boolean existia = false;
        if (diccionario.containsKey(ingles)) {
            System.out.println("La palabra en ingles ya existe.");
            existia = true;
        }
        if (diccionario.containsKey(espanol)) {
            System.out.println("La palabra en espanol ya existe.");
            existia = true;
        }
        if (!existia) {
            diccionario.put(ingles, espanol);
            diccionario.put(espanol, ingles);
            System.out.println("Palabra agregada en ambas direcciones.");
        }
    }
}
