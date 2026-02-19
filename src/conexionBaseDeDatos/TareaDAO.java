package conexionBaseDeDatos;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import estructuraDelProyecto.Tarea;

public class TareaDAO {
	
	
    private final String URL = "jdbc:mysql://localhost:3306/ListaTareas";
    private final String USUARIO = "root";
    private final String CONTRASEÑA = "1111";

    public void agregarTarea(Tarea tarea) {
        try (Connection conn = DriverManager.getConnection(URL, USUARIO, CONTRASEÑA)) {
            String sql = "INSERT INTO Tareas (titulo, descripcion, fecha_vencimiento, estado, etiquetas) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, tarea.getTitulo());
                stmt.setString(2, tarea.getDescripcion());
                stmt.setDate(3, Date.valueOf(tarea.getFechaVencimiento()));
                stmt.setString(4, tarea.getEstado());
                List<String> etiquetas = tarea.getEtiquetas() != null ? tarea.getEtiquetas() : new ArrayList<>();
                stmt.setString(5, String.join(",", etiquetas));
                stmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Manejar la excepción adecuadamente
        }
    }

    public List<Tarea> obtenerTodasTareas() {
        List<Tarea> tareas = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(URL, USUARIO, CONTRASEÑA)) {
            String sql = "SELECT * FROM Tareas";
            try (Statement stmt = conn.createStatement()) {
                ResultSet rs = stmt.executeQuery(sql);
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String titulo = rs.getString("titulo");
                    String descripcion = rs.getString("descripcion");
                    LocalDate fechaVencimiento = rs.getDate("fecha_vencimiento").toLocalDate();
                    String estado = rs.getString("estado");
                    String etiquetasStr = rs.getString("etiquetas");
                    List<String> etiquetas = new ArrayList<>();//
                    if (etiquetasStr != null && !etiquetasStr.isEmpty()) {
                        String[] etiquetasArray = etiquetasStr.split(",");
                        for (String etiqueta : etiquetasArray) {
                            etiquetas.add(etiqueta.trim());
                        }
                    }
                    Tarea tarea = new Tarea(id, titulo, descripcion, fechaVencimiento, estado, etiquetas);
                    tareas.add(tarea);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Manejar la excepción adecuadamente
        }
        return tareas;
    }

    public void marcarTareaComoCompletada(int id) {
        try (Connection conn = DriverManager.getConnection(URL, USUARIO, CONTRASEÑA)) {
            String sql = "UPDATE Tareas SET estado = 'completada' WHERE id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, id);
                stmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Manejar la excepción adecuadamente
        }
    }

    public void actualizarTarea(Tarea tarea) {
        try (Connection conn = DriverManager.getConnection(URL, USUARIO, CONTRASEÑA)) {
            String sql = "UPDATE Tareas SET titulo = ?, descripcion = ?, fecha_vencimiento = ?, estado = ?, etiquetas = ? WHERE id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, tarea.getTitulo());
                stmt.setString(2, tarea.getDescripcion());
                stmt.setDate(3, Date.valueOf(tarea.getFechaVencimiento()));
                stmt.setString(4, tarea.getEstado());
                List<String> etiquetas = tarea.getEtiquetas() != null ? tarea.getEtiquetas() : new ArrayList<>();
                stmt.setString(5, String.join(",", etiquetas));
                stmt.setInt(6, tarea.getId());
                stmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Manejar la excepción adecuadamente
        }
    }

   
    public void eliminarTarea(int id) {
        try (Connection conn = DriverManager.getConnection(URL, USUARIO, CONTRASEÑA)) {
            String sql = "DELETE FROM Tareas WHERE id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, id);
                stmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Manejar la excepción adecuadamente
        }
    }
}