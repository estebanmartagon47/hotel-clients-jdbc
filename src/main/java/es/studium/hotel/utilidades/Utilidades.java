package es.studium.hotel.utilidades;

import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Métodos para leer y validar datos introducidos por teclado.
 * Cada método repite la pregunta hasta que el dato es correcto.
 */
public class Utilidades
{
	private static final Scanner TECLADO = new Scanner(System.in);
	private static final String LETRAS_DNI = "TRWAGMYFPDXBNJZSQVHLCKE";
	private static final String PATRON_EMAIL = "^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)*\\.[A-Za-z]{2,}$";

	// Constructor privado: esta clase solo tiene métodos estáticos
	private Utilidades()
	{
	}

	/**
	 * Lee un número entero.
	 */
	public static int leerEntero(String mensaje)
	{
		while (true)
		{
			String linea = leerLinea(mensaje);
			try
			{
				return Integer.parseInt(linea);
			}
			catch (NumberFormatException e)
			{
				System.out.println("Debes introducir un número entero.");
			}
		}
	}

	/**
	 * Lee un número entero mayor que 0.
	 */
	public static int leerEnteroPositivo(String mensaje)
	{
		while (true)
		{
			int numero = leerEntero(mensaje);
			if (numero > 0)
			{
				return numero;
			}
			System.out.println("El número debe ser mayor que 0.");
		}
	}

	/**
	 * Lee un número entero comprendido entre min y max (ambos incluidos).
	 */
	public static int leerEnteroEnRango(String mensaje, int min, int max)
	{
		while (true)
		{
			int numero = leerEntero(mensaje);
			if (numero >= min && numero <= max)
			{
				return numero;
			}
			System.out.println("El número debe estar entre " + min + " y " + max + ".");
		}
	}

	/**
	 * Lee un texto que no esté vacío y que no supere la longitud máxima.
	 */
	public static String leerTexto(String mensaje, int longitudMaxima)
	{
		while (true)
		{
			String texto = leerLinea(mensaje);
			if (texto.isEmpty())
			{
				System.out.println("Este dato no puede estar vacío.");
			}
			else if (texto.length() > longitudMaxima)
			{
				System.out.println("Máximo " + longitudMaxima + " caracteres.");
			}
			else
			{
				return texto;
			}
		}
	}

	/**
	 * Lee un email con formato válido (usuario@dominio.ext).
	 */
	public static String leerEmail(String mensaje)
	{
		while (true)
		{
			String email = leerTexto(mensaje, 100);
			if (email.matches(PATRON_EMAIL))
			{
				return email.toLowerCase();
			}
			System.out.println("El email no tiene un formato válido (ejemplo: nombre@correo.com).");
		}
	}

	/**
	 * Lee un DNI español: 8 números y la letra correcta.
	 */
	public static String leerDni(String mensaje)
	{
		while (true)
		{
			String dni = leerLinea(mensaje).toUpperCase();
			if (esDniValido(dni))
			{
				return dni;
			}
			System.out.println("DNI no válido: deben ser 8 números y la letra correcta (ejemplo: 12345678Z).");
		}
	}

	/**
	 * Lee una respuesta S/N y devuelve true si es S.
	 */
	public static boolean leerSiNo(String mensaje)
	{
		while (true)
		{
			String respuesta = leerLinea(mensaje + " (S/N): ").toUpperCase();
			if (respuesta.equals("S"))
			{
				return true;
			}
			if (respuesta.equals("N"))
			{
				return false;
			}
			System.out.println("Responde S o N.");
		}
	}

	/**
	 * Cierra el teclado al terminar el programa.
	 */
	public static void cerrarTeclado()
	{
		TECLADO.close();
	}

	// ------------------------------------------------------------------
	// Métodos privados de apoyo
	// ------------------------------------------------------------------

	/**
	 * Muestra el mensaje y lee una línea completa sin espacios al principio ni al final.
	 *
	 * @throws IllegalStateException si ya no se puede leer del teclado
	 *                               (entrada cerrada o Scanner cerrado)
	 */
	private static String leerLinea(String mensaje)
	{
		System.out.print(mensaje);
		try
		{
			return TECLADO.nextLine().trim();
		}
		catch (NoSuchElementException | IllegalStateException e)
		{
			throw new IllegalStateException("No se puede leer del teclado.", e);
		}
	}

	private static boolean esDniValido(String dni)
	{
		if (!dni.matches("\\d{8}[A-Z]"))
		{
			return false;
		}
		try
		{
			int numero = Integer.parseInt(dni.substring(0, 8));
			return dni.charAt(8) == LETRAS_DNI.charAt(numero % 23);
		}
		catch (NumberFormatException e)
		{
			return false;
		}
	}
}
