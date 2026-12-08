/**
 * Entidad del dominio: representa a un cliente válido cargado desde el CSV.
 * Es inmutable: el sistema no modifica ni persiste datos.
 */
public class Cliente {
    private final int id;
    private final String nombre;
    private final String email;
    private final String ciudad;
    private final int edad;

    public Cliente(int id, String nombre, String email, String ciudad, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.ciudad = ciudad;
        this.edad = edad;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public String getCiudad() { return ciudad; }
    public int getEdad() { return edad; }

    @Override
    public String toString() {
        return String.format("%-6d %-18s %-30s %-12s %3d", id, nombre, email, ciudad, edad);
    }
}
