package interfazTareasGUI;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.GridLayout;
import java.awt.HeadlessException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import estructuraDelProyecto.GestorDeTareas;
import estructuraDelProyecto.Tarea;

public class VentanaPrincipalSwing extends JFrame {
	
	
	

	private static final long serialVersionUID = 1L;
	private GestorDeTareas controlador;
	private DefaultTableModel modeloTabla;
	private JTable tablaTareas;
    private JPanel contentPane;
    
    
    
  
	

 

	/**
	 * 
	 * Launch the application.
	 */
    //Inicia la aplicación Swing creando una instancia de InterfazGraficaDeUsuario y haciéndola visible.
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new VentanaPrincipalSwing().setVisible(true);
            }
        });
    }
    
    public VentanaPrincipalSwing() {
        controlador = new GestorDeTareas();//Se inicializa una instancia del ControladorTareas llamada controlador. 
        VentanaPrincipal();
    }
    
	private void VentanaPrincipal() { 
        setTitle("Gestión de Tareas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        												
        setSize(800, 600);
        
        setLocationRelativeTo(null); //Ubica la ventana en el centro de la pantalla del dispositivo del usuario. Cuando se pasa null como argumento, 
        							//el método hace que la ventana aparezca en el centro de la pantalla. 
        							//Esto es útil para centrar la ventana independientemente del tamaño de la pantalla o de la resolución.

        
        
        // Panel principal
        JPanel panelPrincipal = new JPanel(new BorderLayout());

        
        // Tabla de tareas
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Título", "Descripción", "Fecha Vencimiento", "Estado", "Etiquetas"}, 0);
        
        tablaTareas = new JTable(modeloTabla);// Se crea una nueva tabla (JTable) utilizando el modelo de tabla creado anteriormente.
       
        	
        JScrollPane scrollPane = new JScrollPane(tablaTareas);

        // Panel de botones
        JPanel panelBotones = new JPanel(new GridLayout(2, 4, 5, 5));
        
        JButton btnAgregar = new JButton("Agregar Tarea");
        JButton btnMostrarLista = new JButton("Mostrar Todas las Tareas");
        btnMostrarLista.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarTodasLasTareas();
            }
        });
       
        JButton btnMarcarCompletada = new JButton("Marcar Completada");
        btnMarcarCompletada.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	marcarTareaComoCompletada();
            }
        });
       
        JButton btnEliminar = new JButton("Eliminar Tarea");
        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	eliminarTarea();
            }
        });
        
        JButton btnActualizar = new JButton("Actualizar Tarea");
        JButton btnExportarCSV = new JButton("Exportar a CSV");
        JButton btnImportarCSV = new JButton("Importar desde CSV");
        JButton btnExportarJSON = new JButton("Exportar a JSON");
        JButton btnImportarJSON = new JButton("Importar desde JSON");
        JButton btnRecordatorios = new JButton("Generar Recordatorios");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnMostrarLista);
        panelBotones.add(btnMarcarCompletada);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnExportarCSV);
        panelBotones.add(btnImportarCSV);
        panelBotones.add(btnExportarJSON);
        panelBotones.add(btnImportarJSON);
        panelBotones.add(btnRecordatorios);

        panelPrincipal.add(scrollPane, BorderLayout.CENTER); //este componente ocupará la mayor parte del espacio disponible en el centro del panel, 
        													 //lo que permite que la tabla ocupe la mayor parte del área 
        													
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH); //agrego el panel de botones en la parte sur del panel principal

        getContentPane().add(panelPrincipal);

	}
	   private void mostrarTodasLasTareas() {
	        List<Tarea> tareas = controlador.obtenerTodasTareas();
	        modeloTabla.setRowCount(0); //estableSCO el número de filas en 0.
	       // lista de tareas y agregación a la tabla en las filas
	        for (Tarea tarea : tareas) {
	            modeloTabla.addRow(new Object[]{tarea.getId(), tarea.getTitulo(), tarea.getDescripcion(), tarea.getFechaVencimiento(), tarea.getEstado(), String.join(", ", tarea.getEtiquetas())});
	        }
	   }
	        private void eliminarTarea() {
	            int filaSeleccionada = tablaTareas.getSelectedRow();
	     
	            if (filaSeleccionada != -1) {
	                int id = (int) modeloTabla.getValueAt(filaSeleccionada, 0);
	                controlador.eliminarTarea(id);
	                mostrarTodasLasTareas();
	            } else {
	                JOptionPane.showMessageDialog(this, "Seleccione una tarea para eliminar.");
	            }
	        }

	        private void marcarTareaComoCompletada() {
	            int filaSeleccionada = tablaTareas.getSelectedRow();
	            if (filaSeleccionada != -1) {
	                int id = (int) modeloTabla.getValueAt(filaSeleccionada, 0);
	                controlador.marcarTareaComoCompletada(id);
	                mostrarTodasLasTareas();
	            } else {
	                JOptionPane.showMessageDialog(this, "Seleccione una tarea para marcar como completada.");
	            }
	        }



}

	/**
	 * Create the frame.
	 */
	