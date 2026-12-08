/**
 * Representa una línea del CSV que no pudo convertirse en Cliente.
 * Se guarda para el "Reporte de registros inválidos".
 */
public class RegistroInvalido {
    private final int numeroLinea;
    private final String contenido;
    private final String motivo;

    public RegistroInvalido(int numeroLinea, String contenido, String motivo) {
        this.numeroLinea = numeroLinea;
        this.contenido = contenido;
        this.motivo = motivo;
    }

    public int getNumeroLinea() { return numeroLinea; }
    public String getContenido() { return contenido; }
    public String getMotivo() { return motivo; }

    @Override
    public String toString() {
        return String.format("Línea %-5d | %-40s | %s", numeroLinea, motivo, contenido);
    }
}
