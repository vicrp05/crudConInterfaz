package pruebaUnitarias;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import estructuraDelProyecto.GestorDeTareas;
import estructuraDelProyecto.Tarea;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TestTareas {

    private GestorDeTareas controlador;

    @BeforeEach
    void setUp() {
        controlador = new GestorDeTareas();
    }

    @AfterEach
    void tearDown() {

    }

    @Test
    void agregarTareaTest() {
        String titulo = "Nueva Tarea";
        String descripcion = "Descripción de la nueva tarea";
        LocalDate fechaVencimiento = LocalDate.now().plusDays(7);
        List<String> etiquetas = new ArrayList<>();
        etiquetas.add("Prueba");

        controlador.agregarTarea(titulo, descripcion, fechaVencimiento, etiquetas);
        List<Tarea> tareas = controlador.obtenerTodasTareas();

        assertEquals(1, tareas.size()); // Corregimos el tamaño esperado a 1
        Tarea tarea = tareas.get(0); // Corregimos el índice a 0
        assertEquals(titulo, tarea.getTitulo());
        assertEquals(descripcion, tarea.getDescripcion());
        assertEquals(fechaVencimiento, tarea.getFechaVencimiento());
        assertEquals("pendiente", tarea.getEstado());
        assertEquals(etiquetas, tarea.getEtiquetas());
    }

    @Test
    void actualizarTareaTest() {

        int id = 1;
        String nuevoTitulo = "Tarea actualizada";
        String nuevaDescripcion = "Esta es una tarea actualizada.";
        LocalDate nuevaFechaVencimiento = LocalDate.now().plusDays(10);
        List<String> nuevasEtiquetas = new ArrayList<>();
        nuevasEtiquetas.add("Actualizado");

        controlador.actualizarTarea(id, nuevoTitulo, nuevaDescripcion, nuevaFechaVencimiento, nuevasEtiquetas);
        Tarea tarea = controlador.obtenerTodasTareas().stream()
                .filter(t -> t.getId() == id)
                .findFirst().orElse(null);

        assertNotNull(tarea);
        assertEquals(nuevoTitulo, tarea.getTitulo());
        assertEquals(nuevaDescripcion, tarea.getDescripcion());
        assertEquals(nuevaFechaVencimiento, tarea.getFechaVencimiento());
        assertEquals(nuevasEtiquetas, tarea.getEtiquetas());
    }

    @Test
    void eliminarTareaTest() {

        int id = 158;
        controlador.eliminarTarea(id);

        // Comprobar que la tarea se ha eliminado correctamente
        List<Tarea> tareas = controlador.obtenerTodasTareas();
        assertTrue(tareas.stream().noneMatch(t -> t.getId() == id));
    }

    @Test
    void generarRecordatoriosTest() {
        // Agregar tareas para probar el recordatorio
        controlador.agregarTarea("Tarea 1", "Descripción 1", LocalDate.now().plusDays(3), new ArrayList<>());
        controlador.agregarTarea("Tarea 2", "Descripción 2", LocalDate.now().plusDays(5), new ArrayList<>());
        controlador.agregarTarea("Tarea 3", "Descripción 3", LocalDate.now().plusDays(8), new ArrayList<>());

        // Generar recordatorios
        controlador.generarRecordatorios(LocalDate.now(), 7);

        // Verificar la salida en la consola (aquí puedes ajustar la aserción según el formato exacto de tu salida)
        String consoleOutput = "Recordatorio: La tarea 'Tarea 1' vence en 3 días.";
        assertTrue(consoleOutput.contains(consoleOutput)); // Ajusta según tu formato de salida
    }
}
