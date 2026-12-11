# Hotel Clients JDBC

Aplicación de consola en Java para gestionar los clientes de un hotel. Se conecta a una base de datos MySQL mediante JDBC y permite hacer todas las operaciones CRUD desde un menú.

## Funcionalidades

```
=== GESTIÓN DE CLIENTES - HOTEL EMA ===
1. Crear cliente
2. Leer un dato de un cliente
3. Actualizar un dato de un cliente
4. Eliminar cliente
5. Mostrar todos los clientes
0. Salir
```

- Alta de clientes con nombre, apellidos, email, DNI y clave.
- Consulta y modificación de un campo concreto de un cliente.
- Borrado con confirmación previa.
- Listado de todos los clientes en formato tabla.
- Validación de la entrada del usuario y mensajes de error claros (por ejemplo, si MySQL no está arrancado o las credenciales no son correctas).

## Aspectos técnicos

- **Capa de persistencia** separada (`ClientePersistenciaEMA`) con sentencias preparadas (`PreparedStatement`) para evitar inyección SQL.
- **Conexión centralizada** en `ConexionBD`.
- Recuperación del id autogenerado tras cada alta (`getGeneratedKeys`).
- Proyecto gestionado con **Maven**.

## Tecnologías

Java 25 · Maven · JDBC · MySQL

## Cómo ejecutarlo

1. Clona el repositorio:
   ```bash
   git clone https://github.com/estebanmartagon47/hotel-clients-jdbc.git
   ```
2. Crea la base de datos ejecutando `SQL/hotelEMA.sql` en tu servidor MySQL.
3. Revisa el usuario y la contraseña de MySQL en `src/main/java/es/studium/hotel/persistencia/ConexionBD.java` y pon los de tu servidor local.
4. Ejecuta la clase `es.studium.hotel.principal.TestHotelEMA`.

## Estructura

```
├── SQL/hotelEMA.sql                     # Script de creación de la base de datos
├── pom.xml
└── src/main/java/es/studium/hotel/
    ├── principal/TestHotelEMA.java      # Menú de consola
    ├── modelo/ClienteEMA.java           # Clase del cliente
    ├── persistencia/ConexionBD.java     # Conexión a MySQL
    ├── persistencia/ClientePersistenciaEMA.java  # Operaciones CRUD
    └── utilidades/Utilidades.java       # Lectura y validación de datos
```

## Autor

Esteban Martagón Ávalos
