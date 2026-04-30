
package examenia.vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VistaTarea extends JFrame {
    // Componentes obligatorios según el examen
    public JTextField txtCodigo, txtTitulo, txtCurso, txtFecha, txtBuscar;
    public JComboBox<String> cbEstado;
    public JButton btnRegistrar, btnEliminar, btnCambiarEstado, btnBuscar;
    public JTable tablaTareas;
    public DefaultTableModel modeloTabla;

    public VistaTarea() {
        // Configuración de la ventana
        setTitle("Gestión de Tareas Académicas");
        setSize(850, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Panel Superior: Formulario de entrada
        JPanel panelInput = new JPanel(new GridLayout(6, 2, 5, 5));
        panelInput.setBorder(BorderFactory.createTitledBorder("Datos de la Tarea"));

        panelInput.add(new JLabel(" Código:")); txtCodigo = new JTextField(); panelInput.add(txtCodigo);
        panelInput.add(new JLabel(" Título:")); txtTitulo = new JTextField(); panelInput.add(txtTitulo);
        panelInput.add(new JLabel(" Curso:")); txtCurso = new JTextField(); panelInput.add(txtCurso);
        panelInput.add(new JLabel(" Fecha de Entrega:")); txtFecha = new JTextField(); panelInput.add(txtFecha);
        panelInput.add(new JLabel(" Estado:")); 
        cbEstado = new JComboBox<>(new String[]{"Pendiente", "En proceso", "Completada"});
        panelInput.add(cbEstado);

        btnRegistrar = new JButton("Registrar Tarea");
        panelInput.add(new JLabel()); // Espacio vacío
        panelInput.add(btnRegistrar);

        // Centro: Tabla para mostrar tareas
        modeloTabla = new DefaultTableModel(new Object[]{"Código", "Título", "Curso", "Fecha", "Estado"}, 0);
        tablaTareas = new JTable(modeloTabla);
        
        // Panel Inferior: Acciones y Búsqueda
        JPanel panelAcciones = new JPanel(new FlowLayout());
        btnEliminar = new JButton("Eliminar");
        btnCambiarEstado = new JButton("Cambiar Estado");
        txtBuscar = new JTextField(12);
        btnBuscar = new JButton("Buscar");
        
        panelAcciones.add(btnEliminar);
        panelAcciones.add(btnCambiarEstado);
        panelAcciones.add(new JLabel("  Buscar por Código/Título:"));
        panelAcciones.add(txtBuscar);
        panelAcciones.add(btnBuscar);

        // Agregar todo al JFrame principal
        add(panelInput, BorderLayout.NORTH);
        add(new JScrollPane(tablaTareas), BorderLayout.CENTER);
        add(panelAcciones, BorderLayout.SOUTH);
    }
}