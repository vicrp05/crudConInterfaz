package estructuraDelProyecto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class MenuTareas {
    private GestorDeTareas controlador;
    private GestorArchivos manejadorArchivos;
    private Scanner scanner;

    public MenuTareas() {
        this.controlador = new GestorDeTareas();
        this.manejadorArchivos = new GestorArchivos();
        this.scanner = new Scanner(System.in);
    }

    public void mostrarMenu() {
        boolean salir = false;
        while (!salir) {
            System.out.println("----- MENÚ -----");
            System.out.println("1. Agregar Tarea");
            System.out.println("2. Mostrar Todas las Tareas");
            System.out.println("3. Marcar Tarea como Completada");
            System.out.println("4. Actualizar Tarea");
            System.out.println("5. Eliminar Tarea");
            System.out.println("6. Exportar Tareas a CSV");
            System.out.println("7. Importar Tareas desde CSV");
            System.out.println("8. Exportar Tareas a JSON");
            System.out.println("9. Importar Tareas desde JSON");
            System.out.println("10. Generar Recordatorios");
            System.out.println("11. Salir");
            System.out.print("Ingrese su opción: ");
            int opcion = scanner.nextInt();
            switch (opcion) {
                case 1:
                    agregarTarea();
                    break;
                case 2:
                    mostrarTodasTareas();
                    break;
                case 3:
                    marcarTareaComoCompletada();
                    break;
                case 4:
                    actualizarTarea();
                    break;
                case 5:
                    eliminarTarea();
                    break;
                case 6:
                    exportarTareasACSV();
                    break;
                case 7:
                    importarTareasDesdeCSV();
                    break;
                case 8:
                    exportarTareasAJSON();
                    break;
                case 9:
                    importarTareasDesdeJSON();
                    break;
                case 10:
                    generarRecordatorios();
                    break;
                case 11:
                    salir = true;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    public void agregarTarea() {
        scanner.nextLine(); 
        System.out.println("Ingrese el título de la tarea:");
        String titulo = scanner.nextLine();
        System.out.println("Ingrese la descripción de la tarea:");
        String descripcion = scanner.nextLine();
        System.out.println("Ingrese la fecha de vencimiento de la tarea (YYYY-MM-DD):");
        String fechaVencimientoStr = scanner.nextLine();
        LocalDate fechaVencimiento = LocalDate.parse(fechaVencimientoStr);
        System.out.println("Ingrese las etiquetas de la tarea (separadas por coma):");
        String etiquetasStr = scanner.nextLine();
        List<String> etiquetas = new ArrayList<>();
        if (!etiquetasStr.isEmpty()) {
            etiquetas = Arrays.asList(etiquetasStr.split(","));
        }
        controlador.agregarTarea(titulo, descripcion, fechaVencimiento, etiquetas);
        System.out.println("Tarea agregada con éxito.");
    }

    public void mostrarTodasTareas() {
        List<Tarea> tareas = controlador.obtenerTodasTareas();
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas registradas.");
        } else {
            System.out.println("----- LISTA DE TAREAS -----");
            for (Tarea tarea : tareas) {
                System.out.println(tarea.getId() + ". Título: " + tarea.getTitulo());
                System.out.println("   Descripción: " + tarea.getDescripcion());
                System.out.println("   Fecha de vencimiento: " + tarea.getFechaVencimiento());
                System.out.println("   Estado: " + tarea.getEstado());
                System.out.println("   Etiquetas: " + String.join(", ", tarea.getEtiquetas()));
                System.out.println("------------------------");
            }
        }
    }

    public void marcarTareaComoCompletada() {
        System.out.println("Ingrese el ID de la tarea que desea marcar como completada:");
        int id = scanner.nextInt();
        controlador.marcarTareaComoCompletada(id);
        System.out.println("Tarea marcada como completada.");
    }

    public void actualizarTarea() {
        System.out.println("Ingrese el ID de la tarea que desea actualizar:");
        int id = scanner.nextInt();
        scanner.nextLine(); // Consumir el salto de línea
        System.out.println("Ingrese el nuevo título de la tarea:");
        String nuevoTitulo = scanner.nextLine();
        System.out.println("Ingrese la nueva descripción de la tarea:");
        String nuevaDescripcion = scanner.nextLine();
        System.out.println("Ingrese la nueva fecha de vencimiento de la tarea (YYYY-MM-DD):");
        String nuevaFechaVencimientoStr = scanner.nextLine();
        LocalDate nuevaFechaVencimiento = LocalDate.parse(nuevaFechaVencimientoStr);
        System.out.println("Ingrese las nuevas etiquetas de la tarea (separadas por coma):");
        String nuevasEtiquetasStr = scanner.nextLine();
        List<String> nuevasEtiquetas = new ArrayList<>();
        if (!nuevasEtiquetasStr.isEmpty()) {
            nuevasEtiquetas = Arrays.asList(nuevasEtiquetasStr.split(","));
        }
        controlador.actualizarTarea(id, nuevoTitulo, nuevaDescripcion, nuevaFechaVencimiento, nuevasEtiquetas);
        System.out.println("Tarea actualizada con éxito.");
    }

    public void eliminarTarea() {
        System.out.println("Ingrese el ID de la tarea que desea eliminar:");
        int id = scanner.nextInt();
        controlador.eliminarTarea(id);
        System.out.println("Tarea eliminada con éxito.");
    }

    public void exportarTareasACSV() {
        scanner.nextLine(); // Consumir el salto de línea
        System.out.println("Ingrese la ruta del archivo CSV para exportar:");
        String rutaArchivo = scanner.nextLine();
        manejadorArchivos.exportarTareasACSV(rutaArchivo);
    }

    public void importarTareasDesdeCSV() {
        scanner.nextLine(); // Consumir el salto de línea
        System.out.println("Ingrese la ruta del archivo CSV para importar:");
        String rutaArchivo = scanner.nextLine();
        manejadorArchivos.importarTareasDesdeCSV(rutaArchivo);
    }

    public void exportarTareasAJSON() {
        scanner.nextLine(); // Consumir el salto de línea
        System.out.println("Ingrese la ruta del archivo JSON para exportar:");
        String rutaArchivo = scanner.nextLine();
        manejadorArchivos.exportarTareasAJSON(rutaArchivo);
    }

    public void importarTareasDesdeJSON() {
        scanner.nextLine(); // Consumir el salto de línea
        System.out.println("Ingrese la ruta del archivo JSON para importar:");
        String rutaArchivo = scanner.nextLine();
        manejadorArchivos.importarTareasDesdeJSON(rutaArchivo);
    }

    public void generarRecordatorios() {
        System.out.println("Ingrese la cantidad de días antes de la fecha de vencimiento para los recordatorios:");
        long diasAntes = scanner.nextLong();
        LocalDate fechaActual = LocalDate.now();
        controlador.generarRecordatorios(fechaActual, diasAntes);
    }
}