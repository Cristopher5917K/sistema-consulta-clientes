import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * Aplica las reglas de validación a una línea del CSV.
 * Devuelve la lista de errores encontrados (vacía = línea válida).
 */
public class ValidadorCliente {
    public static final int COLUMNAS_ESPERADAS = 5;
    public static final int EDAD_MINIMA = 0;
    public static final int EDAD_MAXIMA = 120;

    // texto@dominio.ext (acepta tildes, como en el archivo entregado)
    private static final Pattern PATRON_EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    /**
     * @param campos      campos de la línea ya separados por coma
     * @param idsCargados ids que ya fueron aceptados (para detectar duplicados)
     */
    public List<String> validar(String[] campos, Set<Integer> idsCargados) {
        List<String> errores = new ArrayList<>();

        if (campos.length < COLUMNAS_ESPERADAS) {
            errores.add("Línea incompleta (" + campos.length + " de " + COLUMNAS_ESPERADAS + " campos)");
            return errores;
        }
        // Campos sobrantes con contenido (ej. columna "extra" = dato_invalido)
        for (int i = COLUMNAS_ESPERADAS; i < campos.length; i++) {
            if (!campos[i].isBlank()) {
                errores.add("Campo adicional no permitido: '" + campos[i].trim() + "'");
                break;
            }
        }

        String id = campos[0].trim();
        String nombre = campos[1].trim();
        String email = campos[2].trim();
        String ciudad = campos[3].trim();
        String edad = campos[4].trim();

        if (id.isEmpty()) {
            errores.add("ID vacío");
        } else if (!esEntero(id) || Integer.parseInt(id) <= 0) {
            errores.add("ID no es un entero positivo: '" + id + "'");
        } else if (idsCargados.contains(Integer.parseInt(id))) {
            errores.add("ID duplicado: " + id);
        }

        if (nombre.isEmpty()) errores.add("Nombre vacío");

        if (email.isEmpty()) {
            errores.add("Email vacío");
        } else if (!PATRON_EMAIL.matcher(email).matches()) {
            errores.add("Email con formato inválido: '" + email + "'");
        }

        if (ciudad.isEmpty()) errores.add("Ciudad vacía");

        if (edad.isEmpty()) {
            errores.add("Edad vacía");
        } else if (!esEntero(edad)) {
            errores.add("Edad no numérica: '" + edad + "'");
        } else {
            int valor = Integer.parseInt(edad);
            if (valor < EDAD_MINIMA || valor > EDAD_MAXIMA) {
                errores.add("Edad fuera de rango: " + valor);
            }
        }
        return errores;
    }

    private boolean esEntero(String texto) {
        if (texto.isEmpty() || texto.length() > 9) return false; // evita overflow de int
        for (char c : texto.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }
}
