package gestorTareas;

import java.util.Scanner;

public class GestorDeTareas {
	
	public static void main (String args[]) {
		
		//Menú de selección
		
		System.out.println("Bienvenido al Gestor de Tareas");
		System.out.println("Menú de opciones/n"
				+ "1. Agregar tarea\r\n"
				+ "2. Ver todas las tareas\r\n"
				+ "3. Marcar tarea como completada\r\n"
				+ "4. Eliminar tarea\r\n"
				+ "5. Ver tareas por prioridad\r\n"
				+ "6. Ver estadísticas\r\n"
				+ "0. Salir");
		
		Scanner sc = new Scanner(System.in);
		
		//Escanner para la selección
		
		System.out.println("Introduzca su elección:");
		int seleccionInicial = sc.nextInt();
		sc.nextLine();
		
		
		
		
		
	}

}
