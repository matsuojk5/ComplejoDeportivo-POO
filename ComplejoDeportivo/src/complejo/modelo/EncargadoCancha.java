package complejo.modelo;

/*
 * Click nbfs:
 * Click nbfs:
 */

/**
 *
 * @author a
 */
public class EncargadoCancha extends Empleado
{

    @Override
    public String getRol()
    
    
    {
        return "Encargado de Cancha";
    }

    public EncargadoCancha(String dni, String nombre, String apellidos, String usuario, String contraseña) {
        super(dni, nombre, apellidos, usuario, contraseña);
    }
    
    
    
    
    
}
