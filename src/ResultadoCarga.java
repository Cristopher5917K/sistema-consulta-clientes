import java.util.Collections;
import java.util.List;

/**
 * Resultado de leer el archivo: clientes válidos + registros inválidos.
 */
public class ResultadoCarga {
    private final List<Cliente> clientesValidos;
    private final List<RegistroInvalido> registrosInvalidos;

    public ResultadoCarga(List<Cliente> clientesValidos, List<RegistroInvalido> registrosInvalidos) {
        this.clientesValidos = clientesValidos;
        this.registrosInvalidos = registrosInvalidos;
    }

    public List<Cliente> getClientesValidos() { return Collections.unmodifiableList(clientesValidos); }
    public List<RegistroInvalido> getRegistrosInvalidos() { return Collections.unmodifiableList(registrosInvalidos); }
    public int getTotalLeidos() { return clientesValidos.size() + registrosInvalidos.size(); }
}
