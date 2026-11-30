package complejo;

import complejo.gestion.Sistema;
import complejo.vista.VentanaLogin;

public class Main {

    public static void main(String[] args) {
        Sistema.cargarDatosPrueba();
        java.awt.EventQueue.invokeLater(() -> new VentanaLogin().setVisible(true));
    }
}
