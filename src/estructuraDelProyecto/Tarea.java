package estructuraDelProyecto;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Tarea {
	private int id;
    private String titulo;
    private String descripcion;
    private LocalDate fechaVencimiento;
    private String estado;
    private List<String> etiquetas;

    public Tarea(int id, String titulo, String descripcion, LocalDate fechaVencimiento, String estado, List<String> etiquetas) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fechaVencimiento = fechaVencimiento;
        this.estado = estado;
        this.etiquetas = etiquetas != null ? etiquetas : new ArrayList<>();
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public List<String> getEtiquetas() {
        return etiquetas;
    }

    public void setEtiquetas(List<String> etiquetas) {
        this.etiquetas = etiquetas != null ? etiquetas : new ArrayList<>();
    }

    @Override
    public String toString() {
        return id + "," + titulo + "," + descripcion + "," + fechaVencimiento + "," + estado + "," + String.join(",", etiquetas);
    }
}