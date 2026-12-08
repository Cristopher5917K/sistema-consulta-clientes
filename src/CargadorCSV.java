import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * RF1: carga los clientes desde clientes.csv.
 * Nunca se cae por una línea mala: la registra como inválida y continúa.
 */
public class CargadorCSV {
    private final ValidadorCliente validador;

    public CargadorCSV(ValidadorCliente validador) {
        this.validador = validador;
    }

    public ResultadoCarga cargar(Path rutaArchivo) throws IOException {
        List<Cliente> validos = new ArrayList<>();
        List<RegistroInvalido> invalidos = new ArrayList<>();
        Set<Integer> idsCargados = new HashSet<>();

        try (BufferedReader lector = Files.newBufferedReader(rutaArchivo, StandardCharsets.UTF_8)) {
            String linea = lector.readLine(); // encabezado
            int numeroLinea = 1;

            while ((linea = lector.readLine()) != null) {
                numeroLinea++;
                if (linea.isBlank()) continue; // líneas en blanco se ignoran

                String[] campos = linea.split(",", -1); // -1 conserva campos vacíos al final
                List<String> errores = validador.validar(campos, idsCargados);

                if (errores.isEmpty()) {
                    Cliente cliente = crearCliente(campos);
                    validos.add(cliente);
                    idsCargados.add(cliente.getId());
                } else {
                    invalidos.add(new RegistroInvalido(numeroLinea, linea, String.join("; ", errores)));
                }
            }
        }
        return new ResultadoCarga(validos, invalidos);
    }

    private Cliente crearCliente(String[] campos) {
        return new Cliente(
                Integer.parseInt(campos[0].trim()),
                campos[1].trim(),
                campos[2].trim(),
                normalizarCiudad(campos[3].trim()),
                Integer.parseInt(campos[4].trim()));
    }

    /** "manta" -> "Manta", para que la ciudad no se duplique por mayúsculas. */
    static String normalizarCiudad(String ciudad) {
        String minusculas = ciudad.toLowerCase(Locale.ROOT);
        return Character.toUpperCase(minusculas.charAt(0)) + minusculas.substring(1);
    }
}
