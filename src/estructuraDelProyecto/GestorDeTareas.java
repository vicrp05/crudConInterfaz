package estructuraDelProyecto;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import conexionBaseDeDatos.TareaDAO;

public class GestorDeTareas {
    private TareaDAO tareaDAO;

    public GestorDeTareas() {
        this.tareaDAO = new TareaDAO();
    }

    public void agregarTarea(String titulo, String descripcion, LocalDate fechaVencimiento, List<String> etiquetas) {
        Tarea tarea = new Tarea(0, titulo, descripcion, fechaVencimiento, "pendiente", etiquetas != null ? etiquetas : new ArrayList<>());
        tareaDAO.agregarTarea(tarea);
    }

    public List<Tarea> obtenerTodasTareas() {
        return tareaDAO.obtenerTodasTareas();
    }

    public void marcarTareaComoCompletada(int id) {
        tareaDAO.marcarTareaComoCompletada(id);
    }

    public void actualizarTarea(int id, String nuevoTitulo, String nuevaDescripcion, LocalDate nuevaFechaVencimiento, List<String> nuevasEtiquetas) {
        Tarea tarea = new Tarea(id, nuevoTitulo, nuevaDescripcion, nuevaFechaVencimiento, "pendiente", nuevasEtiquetas != null ? nuevasEtiquetas : new ArrayList<>());
        tareaDAO.actualizarTarea(tarea);																			
    }

    public void eliminarTarea(int id) {
        tareaDAO.eliminarTarea(id);
    }

    public void generarRecordatorios(LocalDate fechaActual, long diasAntes) {
        List<Tarea> tareas = tareaDAO.obtenerTodasTareas();
        for (Tarea tarea : tareas) {
            LocalDate fechaVencimiento = tarea.getFechaVencimiento();
            long diasHastaVencimiento = ChronoUnit.DAYS.between(fechaActual, fechaVencimiento);
            if (diasHastaVencimiento > 0 && diasHastaVencimiento <= diasAntes) {
                System.out.println("Recordatorio: La tarea '" + tarea.getTitulo() + "' vence en " + diasHastaVencimiento + " días.");
            }
        }
    }
}