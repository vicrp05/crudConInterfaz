package appCRUD;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import estructuraDelProyecto.GestorDeTareas;
import estructuraDelProyecto.MenuTareas;
import estructuraDelProyecto.Tarea;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class AppTareas {
    public static void main(String[] args) {
    	MenuTareas vista = new MenuTareas();
        vista.mostrarMenu();
    }
}
