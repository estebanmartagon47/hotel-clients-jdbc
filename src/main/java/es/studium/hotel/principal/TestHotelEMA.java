package es.studium.hotel.principal;

import java.util.List;

import es.studium.hotel.modelo.ClienteEMA;
import es.studium.hotel.persistencia.ClientePersistenciaEMA;
import es.studium.hotel.utilidades.Utilidades;

/**
 * Clase principal: muestra un menú desde el que se usan todos los
 * métodos CRUD de ClientePersistenciaEMA.
 */
public class TestHotelEMA
{
	// Campos que el usuario puede leer o modificar (el idCliente no se modifica)
	private static final String[] CAMPOS_EDITABLES = { "nombre", "apellidos", "email", "dni", "clave" };

	public static void main(String[] args)
	{
		try
		{
			ejecutarPrograma();
		}
		catch (IllegalStateException e)
		{
			System.out.println("\nERROR de entrada: " + e.getMessage() + " El programa se cierra.");
		}
		catch (Exception e)
		{
			System.out.println("\nERROR inesperado: " + e.getMessage());
		}
		finally
		{
			Utilidades.cerrarTeclado();
		}
	}

	// Bucle principal del programa
	private static void ejecutarPrograma()
	{
		System.out.println("=== GESTIÓN DE CLIENTES - HOTEL EMA ===");
		int opcion;
		do
		{
			mostrarMenu();
			opcion = Utilidades.leerEnteroEnRango("Elige una opción: ", 0, 5);
			switch (opcion)
			{
				case 1 -> opcionCrear();
				case 2 -> opcionLeer();
				case 3 -> opcionActualizar();
				case 4 -> opcionEliminar();
				case 5 -> opcionMostrarTodos();
				case 0 -> System.out.println("¡Hasta pronto!");
			}
		}
		while (opcion != 0);
	}

	private static void mostrarMenu()
	{
		System.out.println();
		System.out.println("1. Crear cliente");
		System.out.println("2. Leer un dato de un cliente");
		System.out.println("3. Actualizar un dato de un cliente");
		System.out.println("4. Eliminar cliente");
		System.out.println("5. Mostrar todos los clientes");
		System.out.println("0. Salir");
	}

	// 1. CREATE
	private static void opcionCrear()
	{
		System.out.println("\n--- Nuevo cliente ---");
		String nombre = Utilidades.leerTexto("Nombre: ", 50);
		String apellidos = Utilidades.leerTexto("Apellidos: ", 100);
		String email = Utilidades.leerEmail("Email: ");
		String dni = Utilidades.leerDni("DNI: ");
		String clave = Utilidades.leerTexto("Clave: ", 50);

		int id = ClientePersistenciaEMA.crearCliente(nombre, apellidos, email, dni, clave);
		if (id > 0)
		{
			System.out.println("Cliente creado con id " + id + ".");
		}
		else
		{
			System.out.println("No se ha podido crear el cliente.");
		}
	}

	// 2. READ
	private static void opcionLeer()
	{
		System.out.println("\n--- Leer un dato ---");
		int id = Utilidades.leerEnteroPositivo("Id del cliente: ");
		if (!existeCliente(id))
		{
			return;
		}
		String campo = elegirCampo();
		String valor = ClientePersistenciaEMA.leerCliente(id, campo);
		if (valor != null)
		{
			System.out.println(campo + " del cliente " + id + ": " + valor);
		}
		else
		{
			System.out.println("No se ha podido leer el dato del cliente " + id + ".");
		}
	}

	// 3. UPDATE
	private static void opcionActualizar()
	{
		System.out.println("\n--- Actualizar un dato ---");
		int id = Utilidades.leerEnteroPositivo("Id del cliente: ");
		if (!existeCliente(id))
		{
			return;
		}
		String campo = elegirCampo();
		String valorActual = ClientePersistenciaEMA.leerCliente(id, campo);
		System.out.println("Valor actual de " + campo + ": " + valorActual);
		String nuevoValor = leerValorDelCampo(campo);

		if (ClientePersistenciaEMA.actualizarCliente(id, campo, nuevoValor))
		{
			System.out.println("Cliente " + id + " actualizado: " + campo + " = "
					+ ClientePersistenciaEMA.leerCliente(id, campo));
		}
		else
		{
			System.out.println("No se ha podido actualizar el cliente " + id + ".");
		}
	}

	// 4. DELETE
	private static void opcionEliminar()
	{
		System.out.println("\n--- Eliminar cliente ---");
		int id = Utilidades.leerEnteroPositivo("Id del cliente: ");
		if (!existeCliente(id))
		{
			return;
		}
		String nombreCompleto = ClientePersistenciaEMA.leerCliente(id, "nombre") + " "
				+ ClientePersistenciaEMA.leerCliente(id, "apellidos");
		if (!Utilidades.leerSiNo("¿Seguro que quieres eliminar a " + nombreCompleto + "?"))
		{
			System.out.println("Operación cancelada.");
			return;
		}
		if (ClientePersistenciaEMA.eliminarCliente(id))
		{
			System.out.println("Cliente " + id + " eliminado.");
		}
		else
		{
			System.out.println("No se ha podido eliminar el cliente " + id + ".");
		}
	}

	// 5. Mostrar todos los clientes de la tabla
	private static void opcionMostrarTodos()
	{
		List<ClienteEMA> clientes = ClientePersistenciaEMA.listarClientes();
		System.out.println("\n--- Clientes guardados en hotelEMA ---");
		if (clientes.isEmpty())
		{
			System.out.println("No hay clientes.");
			return;
		}
		System.out.println(String.format("%-4s %-15s %-25s %-30s %-10s %s",
				"ID", "NOMBRE", "APELLIDOS", "EMAIL", "DNI", "CLAVE"));
		for (ClienteEMA cliente : clientes)
		{
			System.out.println(cliente);
		}
	}

	// ------------------------------------------------------------------
	// Métodos de apoyo
	// ------------------------------------------------------------------

	// Muestra los campos numerados y devuelve el elegido
	private static String elegirCampo()
	{
		for (int i = 0; i < CAMPOS_EDITABLES.length; i++)
		{
			System.out.println((i + 1) + ". " + CAMPOS_EDITABLES[i]);
		}
		int numero = Utilidades.leerEnteroEnRango("Elige el campo: ", 1, CAMPOS_EDITABLES.length);
		return CAMPOS_EDITABLES[numero - 1];
	}

	// Pide el nuevo valor con la validación adecuada para cada campo
	private static String leerValorDelCampo(String campo)
	{
		return switch (campo)
		{
			case "email" -> Utilidades.leerEmail("Nuevo email: ");
			case "dni" -> Utilidades.leerDni("Nuevo DNI: ");
			case "apellidos" -> Utilidades.leerTexto("Nuevos apellidos: ", 100);
			default -> Utilidades.leerTexto("Nuevo valor de " + campo + ": ", 50);
		};
	}

	// Usa leerCliente para comprobar que el id existe antes de seguir
	private static boolean existeCliente(int id)
	{
		if (ClientePersistenciaEMA.leerCliente(id, "idCliente") == null)
		{
			System.out.println("No se ha encontrado ningún cliente con id " + id + ".");
			return false;
		}
		return true;
	}
}
