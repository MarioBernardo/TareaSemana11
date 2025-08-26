package mbernardoc.uea.tareasemana11;

import java.util.HashMap;
import java.util.Map;

/**
 * Diccionario
 * Carga una base minima de 20+ palabras en ambas direcciones.
 * Las claves se almacenan en minusculas y sin tildes.
 */
public class Diccionario {

    public static Map<String, String> cargarBaseBidireccional() {
        Map<String, String> m = new HashMap<>();

        // helper para insertar en ambas direcciones
        java.util.function.BiConsumer<String,String> put2 = (en, es) -> {
            m.put(en, es);
            m.put(es, en);
        };

        put2.accept("time", "tiempo");
        put2.accept("person", "persona");
        put2.accept("year", "ano");
        put2.accept("way", "camino");       // tambien podria ser forma
        put2.accept("day", "dia");
        put2.accept("thing", "cosa");
        put2.accept("man", "hombre");
        put2.accept("world", "mundo");
        put2.accept("life", "vida");
        put2.accept("hand", "mano");
        put2.accept("part", "parte");
        put2.accept("child", "nino");
        put2.accept("eye", "ojo");
        put2.accept("woman", "mujer");
        put2.accept("place", "lugar");
        put2.accept("work", "trabajo");
        put2.accept("week", "semana");
        put2.accept("case", "caso");
        put2.accept("point", "punto");     // tambien podria ser tema
        put2.accept("government", "gobierno");
        put2.accept("company", "empresa");

        return m;
    }
}
