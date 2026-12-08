import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.TreeSet;

/**
 * Almacén en memoria (sin persistencia) con índices para consultas eficientes:
 *  - RF2 buscar por ID          -> HashMap, O(1)
 *  - RF3 listar por ciudad      -> HashMap ciudad -> lista, O(1) + tamaño del resultado
 *  - RF4 ordenado por edad      -> lista ordenada una sola vez al cargar, O(n log n)
 */
public class RepositorioClientes {
    private final Map<Integer, Cliente> porId = new HashMap<>();
    private final Map<String, List<Cliente>> porCiudad = new HashMap<>();
    private final List<Cliente> ordenadosPorEdad;

    public RepositorioClientes(List<Cliente> clientes) {
        for (Cliente c : clientes) {
            porId.put(c.getId(), c);
            porCiudad.computeIfAbsent(clave(c.getCiudad()), k -> new ArrayList<>()).add(c);
        }
        List<Cliente> copia = new ArrayList<>(clientes);
        // Menor a mayor edad; si empatan, por ID para que el orden sea estable y predecible
        copia.sort(Comparator.comparingInt(Cliente::getEdad).thenComparingInt(Cliente::getId));
        ordenadosPorEdad = Collections.unmodifiableList(copia);
    }

    /** RF2 */
    public Optional<Cliente> buscarPorId(int id) {
        return Optional.ofNullable(porId.get(id));
    }

    /** RF3 (no distingue mayúsculas/minúsculas) */
    public List<Cliente> listarPorCiudad(String ciudad) {
        return Collections.unmodifiableList(porCiudad.getOrDefault(clave(ciudad), List.of()));
    }

    /** RF4 */
    public List<Cliente> listarOrdenadoPorEdad() {
        return ordenadosPorEdad;
    }

    public List<String> ciudadesDisponibles() {
        TreeSet<String> ciudades = new TreeSet<>();
        for (List<Cliente> lista : porCiudad.values()) ciudades.add(lista.get(0).getCiudad());
        return new ArrayList<>(ciudades);
    }

    public int cantidad() {
        return porId.size();
    }

    private String clave(String ciudad) {
        return ciudad.trim().toLowerCase(Locale.ROOT);
    }
}
