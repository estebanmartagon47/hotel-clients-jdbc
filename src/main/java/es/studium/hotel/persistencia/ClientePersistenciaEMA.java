package es.studium.hotel.persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import es.studium.hotel.modelo.ClienteEMA;

/**
 * Operaciones CRUD de la tabla clienteEMA de la base de datos hotelEMA.
 * Todas las consultas usan PreparedStatement para evitar inyección SQL
 * y try-with-resources para cerrar siempre conexión, sentencia y resultados.
 */
public class ClientePersistenciaEMA
{
	// Columnas de la tabla que se pueden leer
	private static final String[] CAMPOS = { "idCliente", "nombre", "apellidos", "email", "dni", "clave" };

	// Constructor privado: esta clase solo tiene métodos estáticos
	private ClientePersistenciaEMA()
	{
	}

	/**
	 * CREATE: inserta un cliente nuevo.
	 *
	 * @return el id del nuevo cliente, o -1 si no se ha podido crear
	 */
	public static int crearCliente(String nombre, String apellidos, String email, String dni, String clave)
	{
		if (hayAlgunoVacio(nombre, apellidos, email, dni, clave))
		{
			System.out.println("ERROR: todos los datos del cliente son obligatorios.");
			return -1;
		}
		String sql = "INSERT INTO clienteEMA (nombre, apellidos, email, dni, clave) VALUES (?, ?, ?, ?, ?)";
		try (Connection conexion = ConexionBD.obtenerConexion();
				PreparedStatement sentencia = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS))
		{
			sentencia.setString(1, nombre);
			sentencia.setString(2, apellidos);
			sentencia.setString(3, email);
			sentencia.setString(4, dni);
			sentencia.setString(5, clave);
			sentencia.executeUpdate();
			return obtenerIdGenerado(sentencia);
		}
		catch (SQLIntegrityConstraintViolationException e)
		{
			System.out.println("ERROR: ya existe un cliente con ese DNI o ese email.");
		}
		catch (SQLException e)
		{
			mostrarErrorSQL("crear el cliente", e);
		}
		return -1;
	}

	/**
	 * READ: obtiene el valor de una columna de un cliente.
	 *
	 * @return el valor de la columna "campo" del cliente "idCliente",
	 *         o null si el cliente no existe o se ha producido un error
	 */
	public static String leerCliente(int idCliente, String campo)
	{
		String columna = validarCampo(campo, true);
		if (columna == null)
		{
			return null;
		}
		// El nombre de una columna no se puede pasar con "?", por eso se valida
		// antes contra la lista CAMPOS y solo entonces se concatena.
		String sql = "SELECT " + columna + " FROM clienteEMA WHERE idCliente = ?";
		try (Connection conexion = ConexionBD.obtenerConexion();
				PreparedStatement sentencia = conexion.prepareStatement(sql))
		{
			sentencia.setInt(1, idCliente);
			try (ResultSet resultado = sentencia.executeQuery())
			{
				if (resultado.next())
				{
					return resultado.getString(1);
				}
			}
		}
		catch (SQLException e)
		{
			mostrarErrorSQL("leer el cliente", e);
		}
		return null;
	}

	/**
	 * UPDATE: cambia el valor de una columna de un cliente.
	 * El idCliente no se puede modificar porque es la clave primaria.
	 *
	 * @return true si se ha actualizado el cliente
	 */
	public static boolean actualizarCliente(int idCliente, String campo, String nuevoValor)
	{
		String columna = validarCampo(campo, false);
		if (columna == null)
		{
			return false;
		}
		if (nuevoValor == null || nuevoValor.isBlank())
		{
			System.out.println("ERROR: el nuevo valor no puede estar vacío.");
			return false;
		}
		String sql = "UPDATE clienteEMA SET " + columna + " = ? WHERE idCliente = ?";
		try (Connection conexion = ConexionBD.obtenerConexion();
				PreparedStatement sentencia = conexion.prepareStatement(sql))
		{
			sentencia.setString(1, nuevoValor);
			sentencia.setInt(2, idCliente);
			return sentencia.executeUpdate() > 0;
		}
		catch (SQLIntegrityConstraintViolationException e)
		{
			System.out.println("ERROR: ese " + columna + " ya lo tiene otro cliente.");
		}
		catch (SQLException e)
		{
			mostrarErrorSQL("actualizar el cliente", e);
		}
		return false;
	}

	/**
	 * DELETE: elimina un cliente.
	 *
	 * @return true si se ha eliminado el cliente
	 */
	public static boolean eliminarCliente(int idCliente)
	{
		String sql = "DELETE FROM clienteEMA WHERE idCliente = ?";
		try (Connection conexion = ConexionBD.obtenerConexion();
				PreparedStatement sentencia = conexion.prepareStatement(sql))
		{
			sentencia.setInt(1, idCliente);
			return sentencia.executeUpdate() > 0;
		}
		catch (SQLException e)
		{
			mostrarErrorSQL("eliminar el cliente", e);
		}
		return false;
	}

	/**
	 * Método extra para mostrar por consola todos los clientes guardados.
	 *
	 * @return lista de clientes (vacía si no hay ninguno o si hay un error)
	 */
	public static List<ClienteEMA> listarClientes()
	{
		List<ClienteEMA> clientes = new ArrayList<>();
		String sql = "SELECT idCliente, nombre, apellidos, email, dni, clave FROM clienteEMA ORDER BY idCliente";
		try (Connection conexion = ConexionBD.obtenerConexion();
				PreparedStatement sentencia = conexion.prepareStatement(sql);
				ResultSet resultado = sentencia.executeQuery())
		{
			while (resultado.next())
			{
				clientes.add(new ClienteEMA(
						resultado.getInt("idCliente"),
						resultado.getString("nombre"),
						resultado.getString("apellidos"),
						resultado.getString("email"),
						resultado.getString("dni"),
						resultado.getString("clave")));
			}
		}
		catch (SQLException e)
		{
			mostrarErrorSQL("listar los clientes", e);
		}
		return clientes;
	}

	// ------------------------------------------------------------------
	// Métodos privados de apoyo
	// ------------------------------------------------------------------

	// Lee el id autoincremental que MySQL ha asignado al nuevo cliente
	private static int obtenerIdGenerado(PreparedStatement sentencia) throws SQLException
	{
		try (ResultSet claves = sentencia.getGeneratedKeys())
		{
			if (claves.next())
			{
				return claves.getInt(1);
			}
		}
		return -1;
	}

	/**
	 * Comprueba que "campo" es una columna de la tabla y devuelve su nombre exacto.
	 * Devuelve null (y muestra el error) si no es válido.
	 */
	private static String validarCampo(String campo, boolean permitirId)
	{
		if (campo == null || campo.isBlank())
		{
			System.out.println("ERROR: no se ha indicado el campo.");
			return null;
		}
		for (String columna : CAMPOS)
		{
			if (columna.equalsIgnoreCase(campo.trim()))
			{
				if (!permitirId && columna.equals("idCliente"))
				{
					System.out.println("ERROR: el idCliente no se puede modificar.");
					return null;
				}
				return columna;
			}
		}
		System.out.println("ERROR: el campo \"" + campo + "\" no existe en la tabla clienteEMA.");
		return null;
	}

	private static boolean hayAlgunoVacio(String... valores)
	{
		for (String valor : valores)
		{
			if (valor == null || valor.isBlank())
			{
				return true;
			}
		}
		return false;
	}

	// Traduce los errores SQL más habituales a un mensaje claro
	private static void mostrarErrorSQL(String operacion, SQLException e)
	{
		String mensaje;
		String estado = (e.getSQLState() == null) ? "" : e.getSQLState();
		String texto = (e.getMessage() == null) ? "" : e.getMessage();
		if (e.getErrorCode() == 1045)
		{
			mensaje = "usuario o contraseña de MySQL incorrectos (revisa ConexionBD).";
		}
		else if (e.getErrorCode() == 1049)
		{
			mensaje = "la base de datos hotelEMA no existe (ejecuta hotelEMA.sql).";
		}
		else if (e.getErrorCode() == 1146)
		{
			mensaje = "la tabla clienteEMA no existe (ejecuta hotelEMA.sql).";
		}
		else if (texto.contains("No suitable driver"))
		{
			mensaje = "no se encuentra el driver de MySQL (revisa la dependencia del pom.xml).";
		}
		else if (estado.startsWith("08"))
		{
			mensaje = "no se puede conectar con MySQL. ¿Está arrancado el servidor?";
		}
		else
		{
			mensaje = texto;
		}
		System.out.println("ERROR al " + operacion + ": " + mensaje);
	}
}
