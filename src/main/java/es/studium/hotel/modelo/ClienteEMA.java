package es.studium.hotel.modelo;

/**
 * Clase POJO que representa a un cliente del hotel.
 * Cada atributo se corresponde con una columna de la tabla clienteEMA.
 */
public class ClienteEMA
{
	private int idCliente;
	private String nombre;
	private String apellidos;
	private String email;
	private String dni;
	private String clave;

	// Constructor vacío (obligatorio en un POJO)
	public ClienteEMA()
	{
	}

	// Constructor con todos los atributos
	public ClienteEMA(int idCliente, String nombre, String apellidos, String email, String dni, String clave)
	{
		this.idCliente = idCliente;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.email = email;
		this.dni = dni;
		this.clave = clave;
	}

	// Getters y setters
	public int getIdCliente()
	{
		return idCliente;
	}

	public void setIdCliente(int idCliente)
	{
		this.idCliente = idCliente;
	}

	public String getNombre()
	{
		return nombre;
	}

	public void setNombre(String nombre)
	{
		this.nombre = nombre;
	}

	public String getApellidos()
	{
		return apellidos;
	}

	public void setApellidos(String apellidos)
	{
		this.apellidos = apellidos;
	}

	public String getEmail()
	{
		return email;
	}

	public void setEmail(String email)
	{
		this.email = email;
	}

	public String getDni()
	{
		return dni;
	}

	public void setDni(String dni)
	{
		this.dni = dni;
	}

	public String getClave()
	{
		return clave;
	}

	public void setClave(String clave)
	{
		this.clave = clave;
	}

	@Override
	public String toString()
	{
		return String.format("%-4d %-15s %-25s %-30s %-10s %s",
				idCliente, nombre, apellidos, email, dni, clave);
	}
}
