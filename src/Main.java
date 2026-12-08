import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

/**
 * Punto de entrada. Uso:  java -cp out Main [ruta/clientes.csv]
 * Si no se pasa ruta, busca "clientes.csv" en la carpeta actual.
 */
public class Main {
    public static void main(String[] args) {
        Path ruta = Path.of(args.length > 0 ? args[0] : "clientes.csv");

        if (!Files.isRegularFile(ruta)) {
            System.out.println("No se encontró el archivo: " + ruta.toAbsolutePath());
            System.out.println("Uso: java -cp out Main <ruta/clientes.csv>");
            return;
        }

        try {
            CargadorCSV cargador = new CargadorCSV(new ValidadorCliente());
            ResultadoCarga resultado = cargador.cargar(ruta);
            RepositorioClientes repositorio = new RepositorioClientes(resultado.getClientesValidos());
            new MenuConsola(repositorio, resultado, new Scanner(System.in)).iniciar();
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}
