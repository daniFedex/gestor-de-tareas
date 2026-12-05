package gestorTareas;

import java.util.ArrayList;
import java.util.Scanner;

public class GestorDeTareas {

	public static void main(String args[]) {

		// Menú de selección

		System.out.println("Bienvenido al Gestor de Tareas");
		System.out.println("Menú de opciones/n" + "1. Agregar tarea\r\n" + "2. Ver todas las tareas\r\n"
				+ "3. Marcar tarea como completada\r\n" + "4. Eliminar tarea\r\n" + "5. Ver tareas por prioridad\r\n"
				+ "6. Ver estadísticas\r\n" + "0. Salir");

		Scanner sc = new Scanner(System.in);

		ArrayList<String> tareas = new ArrayList<>();
		ArrayList<String> prioridades = new ArrayList<>();
		ArrayList<Boolean> completadas = new ArrayList<>();

		// Escanner para la selección

		System.out.println("Introduzca su elección:");
		int seleccionInicial = sc.nextInt();
		sc.nextLine();

		System.out.print("Elige una opción: ");

		if (sc.hasNextInt()) {
			if (seleccionInicial >= 0 && seleccionInicial <= 6) {
				if (seleccionInicial == 0) {
					return;
				} else if (seleccionInicial == 1) {
					System.out.println("Inserta el nombre de la tarea:");
					String nombreTarea = sc.nextLine();
					tareas.add(nombreTarea);

					System.out.println("Inserta la prioridad de la tareas (alta/media/baja):");
					String prioridadTarea = sc.nextLine();
					if (!prioridadTarea.equalsIgnoreCase("alta") && !prioridadTarea.equalsIgnoreCase("media")
							&& !prioridadTarea.equalsIgnoreCase("baja")) {
						System.out.println("Introduzca una de las opciones dadas (alta/media/baja):");
						prioridadTarea = sc.nextLine();
					}

					completadas.add(false);

				} else if (seleccionInicial == 2) {
					for (int i = 0; i < tareas.size(); i++) {
						String estado;
						if (completadas.get(i)) {
							estado = "[X]";
						} else {
							estado = "[ ]";
						}
						
						System.out.println(estado + tareas + "(" + prioridades + ")");
					}
				
				}
			} else {

			}
		} else {
			System.out.println("Eso no es un número.");
			System.out.println("Vuelva a intenterlo:");
			seleccionInicial = sc.nextInt();
			sc.nextLine();
		}
	}

}
