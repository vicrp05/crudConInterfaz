# CRUD de Tareas con Interfaz Gráfica

Este proyecto es una aplicación Java para la gestión de tareas, que implementa un CRUD (Crear, Leer, Actualizar, Eliminar) con almacenamiento en archivos CSV, JSON y base de datos, además de una interfaz gráfica de usuario (GUI) desarrollada con Swing.

## Estructura del Proyecto

- **src/**: Código fuente principal.
  - **appCRUD/**: Lógica principal de la aplicación.
  - **archivoCSV/**: Manejo de archivos CSV.
  - **archivoJSON/**: Manejo de archivos JSON.
  - **conexionBaseDeDatos/**: Acceso y gestión de base de datos.
  - **estructuraDelProyecto/**: Clases de dominio y utilidades.
  - **interfazTareasGUI/**: Interfaz gráfica de usuario (Swing).
  - **pruebaUnitarias/**: Pruebas unitarias.
- **bin/**: Archivos compilados y recursos.
- **lib/**: Dependencias externas (si las hay).

## Funcionalidades

- Crear, leer, actualizar y eliminar tareas.
- Almacenamiento de tareas en CSV, JSON y base de datos.
- Interfaz gráfica amigable para la gestión de tareas.
- Pruebas unitarias para asegurar la calidad del código.

## Requisitos

- Java 8 o superior
- IDE recomendado: VS Code, IntelliJ IDEA o NetBeans

## Ejecución

1. Compila el proyecto:
   - Puedes compilar desde tu IDE o usando el siguiente comando en la terminal:
     ```
     javac -d bin src/**/*.java
     ```
2. Ejecuta la aplicación principal:
   - Desde la terminal:
     ```
     java -cp bin appCRUD.AppTareas
     ```
   - O ejecuta la clase `VentanaPrincipalSwing` para la interfaz gráfica:
     ```
     java -cp bin interfazTareasGUI.VentanaPrincipalSwing
     ```

## Créditos

Desarrollado por: [Victor Paredes]

---

¡Personaliza este README con tus datos y detalles adicionales del proyecto si lo deseas!
