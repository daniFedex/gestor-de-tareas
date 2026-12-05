package gestorTareas;

import java.util.ArrayList;
import java.util.Scanner;

public class GestorDeTareas {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// Las listas se crean FUERA del bucle para no perder las tareas
		ArrayList<String> tareas = new ArrayList<>();
		ArrayList<String> prioridades = new ArrayList<>();
		ArrayList<Boolean> completadas = new ArrayList<>();

		System.out.println("Bienvenido al Gestor de Tareas");

		int seleccionInicial = -1;

		// Menú de selección: se repite hasta que el usuario elija 0
		while (seleccionInicial != 0) {

			System.out.println("\nMenú de opciones\n"
					+ "1. Agregar tarea\n"
					+ "2. Ver todas las tareas\n"
					+ "3. Marcar tarea como completada\n"
					+ "4. Eliminar tarea\n"
					+ "5. Ver tareas por prioridad\n"
					+ "6. Ver estadísticas\n"
					+ "0. Salir");
			System.out.print("Elige una opción: ");

			// Validación: si no es un número, se vuelve a pedir
			while (!sc.hasNextInt()) {
				System.out.print("Eso no es un número. Vuelva a intentarlo: ");
				sc.next();
			}
			seleccionInicial = sc.nextInt();
			sc.nextLine();

			// ---------- 1. AGREGAR TAREA ----------
			if (seleccionInicial == 1) {
				System.out.println("Inserta el nombre de la tarea:");
				String nombreTarea = sc.nextLine().trim();

				if (nombreTarea.isEmpty()) {
					System.out.println("Error: la tarea no puede estar vacía");
				} else {
					System.out.println("Inserta la prioridad de la tarea (alta/media/baja):");
					String prioridadTarea = sc.nextLine().trim().toLowerCase();

					while (!prioridadTarea.equals("alta") && !prioridadTarea.equals("media")
							&& !prioridadTarea.equals("baja")) {
						System.out.println("Introduzca una de las opciones dadas (alta/media/baja):");
						prioridadTarea = sc.nextLine().trim().toLowerCase();
					}

					// Los tres add juntos para que las listas sigan sincronizadas
					tareas.add(nombreTarea);
					prioridades.add(prioridadTarea);
					completadas.add(false);
					System.out.println("Tarea agregada correctamente");
				}

			// ---------- 2. VER TODAS LAS TAREAS ----------
			} else if (seleccionInicial == 2) {
				if (tareas.isEmpty()) {
					System.out.println("No hay tareas todavía");
				} else {
					for (int i = 0; i < tareas.size(); i++) {
						String estado;
						if (completadas.get(i)) {
							estado = "[X]";
						} else {
							estado = "[ ]";
						}
						System.out.println((i + 1) + ". " + estado + " " + tareas.get(i)
								+ " (" + prioridades.get(i).toUpperCase() + ")");
					}
				}

			// ---------- 3. MARCAR COMO COMPLETADA ----------
			} else if (seleccionInicial == 3) {
				String tareaCompletada;

				if (tareas.isEmpty()) {
					System.out.println("No hay tareas disponibles");
				} else {
					for (int i = 0; i < tareas.size(); i++) {
						if (!completadas.get(i)) {
							System.out.println(tareas.get(i));
						}
					}

					System.out.println("Indica el nombre de la tarea completada:");
					tareaCompletada = sc.nextLine();

					boolean encontrada = false;
					for (int i = 0; i < tareas.size(); i++) {
						if (tareaCompletada.equals(tareas.get(i))) {
							encontrada = true;
							if (completadas.get(i)) {
								System.out.println("La tarea ya estaba previamente completada");
							} else {
								completadas.set(i, true);
								System.out.println("La tarea fue completada con éxito");
							}
						}
					}

					if (!encontrada) {
						System.out.println("Tarea no disponible");
					}
				}

			// ---------- 4. ELIMINAR TAREA ----------
			} else if (seleccionInicial == 4) {
				String tareaEliminada;

				if (tareas.isEmpty()) {
					System.out.println("No hay tareas disponibles");
				} else {
					for (int i = 0; i < tareas.size(); i++) {
						System.out.println(tareas.get(i));
					}

					System.out.println("Introduzca el nombre de la tarea que desea eliminar:");
					tareaEliminada = sc.nextLine();

					boolean encontrada = false;
					for (int i = 0; i < tareas.size(); i++) {
						if (tareaEliminada.equals(tareas.get(i))) {
							encontrada = true;
							System.out.println("Seguro que desea eliminar esta tarea (s/n):");
							String confirmacion = sc.nextLine();

							if (confirmacion.equals("s")) {
								tareas.remove(i);
								prioridades.remove(i);
								completadas.remove(i);
								System.out.println("Tarea eliminada correctamente");
							} else {
								System.out.println("Eliminación cancelada");
							}
							break;
						}
					}

					if (!encontrada) {
						System.out.println("Tarea no disponible");
					}
				}

			// ---------- 5. FILTRAR POR PRIORIDAD ----------
			} else if (seleccionInicial == 5) {
				if (tareas.isEmpty()) {
					System.out.println("No hay tareas disponibles");
				} else {
					System.out.println("Introduzca la prioridad que desea filtrar (alta/media/baja)");
					String prioridadElegida = sc.nextLine().trim().toLowerCase();

					boolean encontrada = false;
					for (int i = 0; i < tareas.size(); i++) {
						if (prioridades.get(i).equals(prioridadElegida)) {
							encontrada = true;
							String estado;
							if (completadas.get(i)) {
								estado = "[X]";
							} else {
								estado = "[ ]";
							}
							System.out.println(estado + " " + tareas.get(i));
						}
					}

					if (!encontrada) {
						System.out.println("No hay tareas con esa prioridad");
					}
				}

			// ---------- 6. ESTADÍSTICAS ----------
			} else if (seleccionInicial == 6) {
				System.out.println("ESTADÍSTICAS");
				System.out.println("Total de tareas: " + tareas.size());

				int hechas = 0;
				for (int i = 0; i < tareas.size(); i++) {
					if (completadas.get(i)) {
						hechas++;
					}
				}

				System.out.println("Total de tareas completadas: " + hechas);

				int noHechas = tareas.size() - hechas;
				System.out.println("Total de tareas pendientes: " + noHechas);

				int porcentaje = 0;
				if (tareas.size() > 0) {
					porcentaje = hechas * 100 / tareas.size();
				}
				System.out.println("Porcentaje: " + porcentaje + "%");

			// ---------- 0. SALIR ----------
			} else if (seleccionInicial == 0) {
				System.out.println("¡Hasta luego!");

			} else {
				System.out.println("Opción no válida");
			}
		}

		sc.close();
	}
}