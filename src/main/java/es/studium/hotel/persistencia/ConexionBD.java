package es.studium.hotel.persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Centraliza los datos de conexión a la base de datos hotelEMA.
 * USUARIO y CLAVE son los del servidor MySQL local.
 */
public class ConexionBD
{
	private static final String URL = "jdbc:mysql://localhost:3306/hotelEMA";
	private static final String USUARIO = "root";
	private static final String CLAVE = "Studium2025#";

	// Constructor privado: esta clase solo tiene métodos estáticos
	private ConexionBD()
	{
	}

	/**
	 * Abre una conexión nueva con la base de datos.
	 * Quien la llame debe cerrarla (se hace con try-with-resources).
	 *
	 * @throws SQLException si el servidor no está arrancado, la base de datos
	 *                      no existe o el usuario/clave no son correctos
	 */
	public static Connection obtenerConexion() throws SQLException
	{
		return DriverManager.getConnection(URL, USUARIO, CLAVE);
	}
}
