# Gestor de Tareas en Java

Aplicación de consola para organizar tareas del día a día. Es mi primer proyecto completo en Java, hecho para practicar los fundamentos del lenguaje.

## Funcionalidades

- **Agregar tareas** con prioridad (alta, media o baja)
- **Ver todas las tareas** con su estado: `[ ]` pendiente, `[X]` completada
- **Marcar tareas como completadas** escribiendo su nombre
- **Eliminar tareas**, con confirmación antes de borrar
- **Filtrar tareas** por prioridad
- **Ver estadísticas**: total, completadas, pendientes y porcentaje de progreso
- **Validación de entradas**: el programa no se rompe si escribes letras en el menú, si dejas una tarea vacía o si escribes una prioridad que no existe

## Conceptos de Java utilizados

- `ArrayList` (tres listas paralelas sincronizadas: tareas, prioridades y estados)
- `Scanner` para leer datos del usuario
- Bucles `for` y `while`
- Condicionales `if / else if / else`
- Validación de datos con `hasNextInt()`
- Variable "bandera" (`boolean`) para saber si una búsqueda ha tenido éxito

## Cómo ejecutarlo

Necesitas tener instalado Java (JDK 11 o superior).

**Desde un IDE (VS Code, Eclipse o IntelliJ):** abre el proyecto y ejecuta la clase `GestorDeTareas`.

**Desde la terminal**, situándote en la carpeta `src`:

```bash
javac gestorTareas/GestorDeTareas.java
java gestorTareas.GestorDeTareas
```

## Ejemplo de uso

```
Bienvenido al Gestor de Tareas

Menú de opciones
1. Agregar tarea
2. Ver todas las tareas
3. Marcar tarea como completada
4. Eliminar tarea
5. Ver tareas por prioridad
6. Ver estadísticas
0. Salir
Elige una opción: 2
1. [ ] Estudiar Java (ALTA)
2. [X] Subir proyecto a GitHub (MEDIA)
3. [ ] Leer un libro (BAJA)

Elige una opción: 6
ESTADÍSTICAS
Total de tareas: 3
Total de tareas completadas: 1
Total de tareas pendientes: 2
Porcentaje: 33%
```

## Historial de versiones

- **v1.0**: Versión inicial. Todo el código en el método `main`, usando listas paralelas.

## Próximas mejoras

- [ ] Dividir el código en métodos
- [ ] Crear una clase `Tarea` (Programación Orientada a Objetos)
- [ ] Guardar las tareas en un archivo para no perderlas al cerrar
- [ ] Añadir fecha límite a cada tarea
