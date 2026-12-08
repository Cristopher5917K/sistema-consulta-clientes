# Sistema de Consulta de Clientes

Aplicación de consola en **Java** que carga `clientes.csv`, valida cada registro y permite consultas simples. No guarda cambios (todo vive en memoria) y no usa servidores externos.

## Requisitos
- JDK 17 o superior (probado con JDK 21). Sin librerías externas.

## Compilar y ejecutar
Desde la carpeta del proyecto:

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out Main clientes.csv
```

En Windows, si las tildes salen raras en la consola, ejecuta antes `chcp 65001`.

## Requerimientos funcionales → dónde están en el código

| RF | Descripción | Clase / método |
|----|-------------|----------------|
| RF1 | Carga desde CSV (id, nombre, email, ciudad, edad) | `CargadorCSV.cargar()` + `ValidadorCliente.validar()` |
| RF2 | Búsqueda por ID | `RepositorioClientes.buscarPorId()` (HashMap, O(1)) |
| RF3 | Listado por ciudad | `RepositorioClientes.listarPorCiudad()` (índice por ciudad, sin distinguir mayúsculas) |
| RF4 | Listado ordenado por edad (menor a mayor) | `RepositorioClientes.listarOrdenadoPorEdad()` (se ordena una vez al cargar) |
| —  | Ignorar y reportar registros inválidos sin fallar | `RegistroInvalido`, opción 4 del menú |

## Reglas de validación
Una línea se rechaza (y se reporta con su número de línea y motivo) si:
- tiene menos de 5 campos, o trae contenido en columnas adicionales (ej. `dato_invalido`);
- el ID está vacío, no es un entero positivo o está duplicado;
- el nombre, el email o la ciudad están vacíos, o el email no tiene formato `texto@dominio.ext`;
- la edad está vacía, no es numérica o está fuera de 0–120.

Las ciudades escritas en minúscula (ej. `manta`) **no** se rechazan: se normalizan a `Manta`.

Con el archivo entregado: **1000 leídos → 939 válidos, 61 inválidos**.

## Estructura
```
src/
  Main.java                 punto de entrada
  MenuConsola.java          interfaz con el Administrador
  CargadorCSV.java          lectura del archivo
  ValidadorCliente.java     reglas de validación
  ResultadoCarga.java       válidos + inválidos
  RepositorioClientes.java  consultas en memoria
  Cliente.java              entidad
  RegistroInvalido.java     línea rechazada + motivo
docs/
  DiagramaClases.drawio     diagrama de clases que corresponde a este código
```
