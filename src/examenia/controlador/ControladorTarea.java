
package examenia.controlador;
import examenia.modelo.Tarea;
import examenia.vista.VistaTarea;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.table.DefaultTableModel;

public class ControladorTarea implements ActionListener {
    private VistaTarea vista;

    public ControladorTarea(VistaTarea vista) {
        this.vista = vista;
        this.vista.btnRegistrar.addActionListener(this); // Uso de ActionListener
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnRegistrar) {
            // Lógica para registrar y mostrar en pantalla
            DefaultTableModel modelo = (DefaultTableModel) vista.tblTareas.getModel();
            modelo.addRow(new Object[]{
                vista.txtCodigo.getText(), 
                vista.txtTitulo.getText(), 
                vista.txtCurso.getText(), 
                vista.txtFecha.getText(), 
                vista.txtEstado.getText()
            });
        }
    }
}