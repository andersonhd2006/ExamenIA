
package examenia.main;

import examenia.vista.VistaTarea;
import examenia.controlador.ControladorTarea;

public class Main {
    public static void main(String[] args) {
        VistaTarea vista = new VistaTarea();
        new ControladorTarea(vista);
        vista.setVisible(true);
    }   
}
