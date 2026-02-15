package estructuraDelProyecto;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import archivoJSON.LocalDateAdapter;
import conexionBaseDeDatos.TareaDAO;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class GestorArchivos {
    private TareaDAO tareaDAO;

    public GestorArchivos() {
        this.tareaDAO = new TareaDAO();
    }

    public void exportarTareasACSV(String rutaArchivo) {
        try (PrintWriter writer = new PrintWriter(new File(rutaArchivo))) {
            List<Tarea> tareas = tareaDAO.obtenerTodasTareas();
            for (Tarea tarea : tareas) {
                writer.println(tarea.toString());
            }
            System.out.println("Tareas exportadas a CSV con éxito.");
        } catch (FileNotFoundException e) {
            System.err.println("Error: No se pudo encontrar o crear el archivo especificado.");
            e.printStackTrace();
        }
    }

    public List<Tarea> importarTareasDesdeCSV(String rutaArchivo) {
        List<Tarea> tareas = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(rutaArchivo))) {
            while (scanner.hasNextLine()) {
                String linea = scanner.nextLine();
                String[] datos = linea.split(",");
                int id = Integer.parseInt(datos[0]);
                String titulo = datos[1];
                String descripcion = datos[2];
                LocalDate fechaVencimiento = LocalDate.parse(datos[3]);
                String estado = datos[4];
                List<String> etiquetas = new ArrayList<>();
                if (datos.length > 5) {
                    String[] etiquetasArray = datos[5].split(",");
                    for (String etiqueta : etiquetasArray) {
                        etiquetas.add(etiqueta.trim());
                    }
                }
                Tarea tarea = new Tarea(id, titulo, descripcion, fechaVencimiento, estado, etiquetas);
                tareas.add(tarea);
                tareaDAO.agregarTarea(tarea);
            }
            System.out.println("Tareas importadas desde CSV con éxito.");
        } catch (FileNotFoundException e) {
            System.err.println("Error: No se pudo encontrar el archivo especificado.");
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Error: Ocurrió un problema al importar las tareas.");
            e.printStackTrace();
        }
        return tareas;
    }

    public void exportarTareasAJSON(String rutaArchivo) {
        List<Tarea> tareas = tareaDAO.obtenerTodasTareas();
        try (FileWriter writer = new FileWriter(rutaArchivo)) {
            Gson gson = new GsonBuilder()
                    .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
                    .setPrettyPrinting()
                    .create();
            gson.toJson(tareas, writer);
            System.out.println("Tareas exportadas a JSON con éxito.");
        } catch (IOException e) {
            System.err.println("Error: No se pudo exportar las tareas a JSON.");
            e.printStackTrace();
        }
    }

    public void importarTareasDesdeJSON(String rutaArchivo) {
        try {
            String json = new String(Files.readAllBytes(Paths.get(rutaArchivo)));
            Gson gson = new GsonBuilder()
                    .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
                    .create();
            Tarea[] tareasArray = gson.fromJson(json, Tarea[].class);
            List<Tarea> tareas = Arrays.asList(tareasArray);
            for (Tarea tarea : tareas) {
                tareaDAO.agregarTarea(tarea);
            }
            System.out.println("Tareas importadas desde JSON con éxito.");
        } catch (IOException e) {
            System.err.println("Error: No se pudo importar las tareas desde JSON.");
            e.printStackTrace();
        }
    }
    }