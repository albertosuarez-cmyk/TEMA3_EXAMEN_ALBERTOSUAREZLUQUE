package examentema3;

import java.util.Scanner;

public class ExamenTema3 {

	public static void main(String[] args) {

		// ESCANER REALIZADO PARA LAS SOLICITUDES NECESARIOS
		Scanner sc = new Scanner(System.in);

		// INT PARA MOVERSE EN EL MENU
		int menu = 0;

		// CREACIÓN DE ARRAY SALA
		String[][] sala = new String[6][10];

		// FOR QUE ASIGNA EL VALOR "L" (LIBRE) A TODOS LOS ASIENTOS DE LA SALA
		for (int i = 0; i < sala.length; i++) {

			for (int j = 0; j < sala[i].length; j++) {
				sala[i][j] = "L";
			}
		}
																																																								
		//TRY CATCH QUE RECOGERA TODA LA INFORMACIÓN EN CASO DE ALGUN ERROR Y NOS INDICARA EL ERROR EN CUESTION
		try {

			// MENU CON INTERFAZ QUE SE EJECUTARA HASTA QUE EL USUARIO NO ELIGA LA OPCIÓN 7
			do {

				// MENU A MOSTAR
				System.out.println("TEATRO \r\n" + "1. Mostrar sala \r\n" + "2. Reservar asiento suelto \r\n"
						+ "3. Reservar grupo en una fila \r\n" + "4. Confirmar reservas (R -> O) \r\n"
						+ "5. Cancelar reservas (R -> L) \r\n" + "6. Estadísticas \r\n" + "7. Salir");
				menu = sc.nextInt();

				// SWITCH REPRESENTANTE DE LAS OPCIONES DEL MENU
				switch (menu) {

				// CASE 1 MUESTRA EN UNA TABLA LOS ASIENTOS DE LA SALA, INDICA ADEMAS SI ESTAN
				// LIBRES, RESERVADOS O OCUPADOS
				case 1:
					pintarSala(sala);
					break;

				// CASE 2 PERMITE RESERVAR UN UNICO ASIENTO, MARCANDOLO COMO RESERVADO
				case 2:
					System.out.println("Por favor, introduzca la fila del asiento: ");
					int linea = sc.nextInt();
					System.out.println("Por favor, introduzca la columna del asiento: ");
					int asiento = sc.nextInt();
					System.out.println(reservarAsiento(sala, linea, asiento));
					break;

				// CASE 3 PERMITE RESERVAR UN CONJUNTO DE ASIENTOS EN UNA FILA DETERMINADA
				case 3:
					System.out.println("Por favor, introduzca la fila de sus asientos: ");
					int lineaFila = sc.nextInt();
					System.out.println("Por favor, introduzca el número de personas: ");
					int numPersonas = sc.nextInt();
					System.out.println(reservarGrupoEnFila(sala, lineaFila, numPersonas));
					break;

				// CASE 4 CONFIRMA LAS RESERVAS Y TRANSFORMA LOS ASIENTOS "R" EN ASIENTOS "O"
				case 4:
					confirmarReservas(sala);
					System.out.println("Reservas confirmadas");
					break;

				// CASE 5 CANCELA LAS RESERVAS, TRANSFORMANDO LOS ASIENTOS "R" EN ASIENTOS "L"
				case 5:
					cancelarReservas(sala);
					break;

				// CASE 6 MUESTRA LAS ESTADISTICAS DE LA SALA, INDICANDO EL NUMERO TOTAL DE
				// ASIENTOS LIBRES, RESERVADOS Y OCUPADOS, ADEMAS DE MOSTRAR UN PORCENTAJE DE
				// LOS ASIENTOS OCUPADOS Y EL NUMERO DE FILA CON MAS ASIENTOS OCUPADOS
				case 6:
					mostrarEstadisticas(sala);
					break;

				// CASE 7 CIERRA LA INTERZA, TERMINANDO CON EL PROGRAMA
				case 7:
					menu = 7;
					break;
				}

			} while (menu != 7);

			System.out.println("Gracias por su visita");

			// ESCANER CERRADO
			sc.close();

		} catch (Exception e) {

			System.out.println("Ha ocurrido el siguiente error: " + e);

		}

	}

	// FUNCION QUE ENSEÑA UNA TABLA DE LAS FILAS. SU NUMERO DE FILA Y COLUMNA, Y SI
	// EL ASIENTO ESTA O NO CUPADO
	private static void pintarSala(String[][] sala) {

		int contador = 0;

		System.out.println("        0 1 2 3 4 5 6 7 8 9");
		for (int i = 0; i < sala.length; i++) {
			System.out.print("FILA " + contador + ": ");
			contador++;
			for (int j = 0; j < sala[i].length; j++) {
				System.out.print(sala[i][j] + " ");
			}

			System.out.println("");
		}

	}

	// FUNCION QUE ENSEÑA SI LA POSICION SELECCIONADA EN LA FILA Y LA COLUMNA DE LA
	// SALA ESTA PERMITIDA Y NO EXCEDE SUS LIMITES
	private static boolean esPosicionValida(String[][] sala, int fila, int columna) {

		boolean asientoPermitido = false;

		if (fila > -1 && fila < 6 && columna > -1 && columna < 10) {
			asientoPermitido = true;
		}

		return asientoPermitido;
	}

	// FUNCION QUE PERMITE CONTAR EL NUMERO DE ASIENTOS QUE TIENE LA SALCON EL
	// ESTADO ASIGNADO
	private static int contarEstado(String[][] sala, String estado) {

		estado = estado.toUpperCase();
		int contador = 0;

		for (int i = 0; i < sala.length; i++) {

			for (int j = 0; j < sala[i].length; j++) {
				if (sala[i][j].equals(estado)) {
					contador++;
				}
			}
		}

		return contador;
	}

	// FUNCION QUE PERMITE RESERVAR ASIENTOS SIEMPRE Y CUANDO ESTOS ASIENTOS ESTEN
	// LIBRES. EN CASO CONTRARIO DIRA QUE LA ACCIÓN NO ESTA DISPONIBLE
	private static boolean reservarAsiento(String[][] sala, int linea, int columna) {

		boolean permitido = false;

		if (sala[linea][columna].equals("L") && esPosicionValida(sala, linea, columna)) {
			sala[linea][columna] = "R";
			permitido = true;
			System.out.println("Acción realizada correctamente");
		} else {
			System.out.println("Acción no disponible");
		}

		return permitido;
	}

	// FUNCION QUE PERMITE RESERVAR EN UNA SOLA FILA UN NUMERO DETERMINADO DE
	// ASIENTOS. SI ESOS ASIENTOS NO SE ENCUENTRAN LIBRES CONSECUTIVAMENTE NO SE
	// PODRA REALIZAR LA RESERVA
	private static boolean reservarGrupoEnFila(String[][] sala, int fila, int numeroPersonas) {

		int asientosReservados = 0;
		int posicion = 0;
		int asientosLibresConsecutivos = 0;
		boolean completado = false;

		for (int i = 0; i < sala[fila].length; i++) {
			if (sala[fila][i].equals("L")) {
				asientosLibresConsecutivos += 1;
			}
			if (sala[fila][i].equals("R") || sala[fila][i].equals("O")) {
				asientosLibresConsecutivos = 0;
				posicion = sala[fila][i].length();
			}
			if (asientosLibresConsecutivos == numeroPersonas) {

				for (int j = posicion + 1; asientosReservados < numeroPersonas; j++) {
					sala[fila][j] = "R";
					asientosReservados++;
				}
				completado = true;
				break;
			}
		}

		if (completado) {
			System.out.println("Acción realizada con exito");
		} else {
			System.out.println("Acción no disponible");
		}

		return completado;
	}

	// FUNCION QUE PERMITE CONFIRMAR TODAS LAS RESERVAS, CONVIRTIENDOLAS DE "R" A "O"
	private static void confirmarReservas(String[][] sala) {

		for (int i = 0; i < sala.length; i++) {

			for (int j = 0; j < sala[i].length; j++) {
				if (sala[i][j].equals("R")) {
					sala[i][j] = "O";
				}
			}
		}
	}

	// FUNCION QUE PERMITE CANCELAR TODAS LAS RESERVAS, CONVIRTIENDOLAS DE "R" A "L"
	static void cancelarReservas(String[][] sala) {

		for (int i = 0; i < sala.length; i++) {

			for (int j = 0; j < sala[i].length; j++) {
				if (sala[i][j].equals("R")) {
					sala[i][j] = "L";
				}
			}
		}
	}

	// FUNCION QUE PERMITE MOSTRAR EL NUMERO TOTAL DE ASIENTOS LIBRES, RESERVADOS Y
	// OCUPADOS, ADEMAS DEL PORCENTAJE DE OCUPADOS
	static void mostrarEstadisticas(String[][] sala) {

		int libres = 0;
		int reservados = 0;
		int ocupados = 0;

		for (int i = 0; i < sala.length; i++) {

			for (int j = 0; j < sala[i].length; j++) {
				if (sala[i][j].equals("L")) {
					libres += 1;
				}
				if (sala[i][j].equals("R")) {
					reservados += 1;
				}
				if (sala[i][j].equals("O")) {
					ocupados += 1;

				}

			}
		}

		int lineaMasOcupada = 0;
		int contador = 0;
		
		for (int i = 0; i < sala.length; i++) {

			for (int j = 0; j < sala[i].length; j++) {

				if (sala[i][j].equals("O")) {
					lineaMasOcupada++;
				}

				if (lineaMasOcupada > contador) {
					contador = lineaMasOcupada;
				}
			}

			lineaMasOcupada = 0;
		}

		System.out.println("Asientos Libres: " + libres + " | Asientos Reservados: " + reservados
				+ " | Asientos Ocupados: " + ocupados + " | Porcentaje de ocupados: " + ((ocupados * 100) / 60)
				+ " % | Fila mas ocupada: " + contador);

	}

}
