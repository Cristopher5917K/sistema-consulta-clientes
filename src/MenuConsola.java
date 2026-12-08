import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Interfaz de consola para el actor "Administrador" del diagrama de contexto.
 */
public class MenuConsola {
    private static final String ENCABEZADO =
            String.format("%-6s %-18s %-30s %-12s %3s", "ID", "NOMBRE", "EMAIL", "CIUDAD", "EDAD");

    private final RepositorioClientes repositorio;
    private final ResultadoCarga resultado;
    private final Scanner entrada;

    public MenuConsola(RepositorioClientes repositorio, ResultadoCarga resultado, Scanner entrada) {
        this.repositorio = repositorio;
        this.resultado = resultado;
        this.entrada = entrada;
    }

    public void iniciar() {
        mostrarResumenCarga();
        boolean salir = false;
        while (!salir) {
            System.out.println();
            System.out.println("========= SISTEMA DE CONSULTA DE CLIENTES =========");
            System.out.println(" 1. Buscar cliente por ID");
            System.out.println(" 2. Listar clientes por ciudad");
            System.out.println(" 3. Listar clientes ordenados por edad");
            System.out.println(" 4. Ver reporte de registros inválidos");
            System.out.println(" 0. Salir");
            String opcion = leer("Seleccione una opción: ");
            if (opcion == null) break; // fin de la entrada

            switch (opcion) {
                case "1" -> buscarPorId();
                case "2" -> listarPorCiudad();
                case "3" -> imprimirTabla(repositorio.listarOrdenadoPorEdad());
                case "4" -> mostrarInvalidos();
                case "0" -> salir = true;
                default -> System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
        System.out.println("Hasta luego.");
    }

    private void mostrarResumenCarga() {
        System.out.println("Registros leídos:   " + resultado.getTotalLeidos());
        System.out.println("Registros válidos:  " + resultado.getClientesValidos().size());
        System.out.println("Registros inválidos:" + String.format("%4d", resultado.getRegistrosInvalidos().size())
                + "  (ver opción 4)");
    }

    private void buscarPorId() {
        String texto = leer("Ingrese el ID: ");
        if (texto == null) return;
        try {
            int id = Integer.parseInt(texto.trim());
            Optional<Cliente> cliente = repositorio.buscarPorId(id);
            if (cliente.isPresent()) {
                imprimirTabla(List.of(cliente.get()));
            } else {
                System.out.println("No existe un cliente válido con ID " + id + ".");
            }
        } catch (NumberFormatException e) {
            System.out.println("El ID debe ser un número entero.");
        }
    }

    private void listarPorCiudad() {
        System.out.println("Ciudades disponibles: " + String.join(", ", repositorio.ciudadesDisponibles()));
        String ciudad = leer("Ingrese la ciudad: ");
        if (ciudad == null) return;
        List<Cliente> clientes = repositorio.listarPorCiudad(ciudad);
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados en '" + ciudad.trim() + "'.");
        } else {
            imprimirTabla(clientes);
        }
    }

    private void mostrarInvalidos() {
        List<RegistroInvalido> invalidos = resultado.getRegistrosInvalidos();
        System.out.println("--- " + invalidos.size() + " registros inválidos (no se cargaron) ---");
        invalidos.forEach(System.out::println);
    }

    private void imprimirTabla(List<Cliente> clientes) {
        System.out.println(ENCABEZADO);
        System.out.println("-".repeat(ENCABEZADO.length()));
        clientes.forEach(System.out::println);
        System.out.println("Total: " + clientes.size() + " cliente(s)");
    }

    private String leer(String mensaje) {
        System.out.print(mensaje);
        return entrada.hasNextLine() ? entrada.nextLine() : null;
    }
}
