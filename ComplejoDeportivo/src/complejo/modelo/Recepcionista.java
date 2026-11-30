package complejo.modelo;

/*
 * Click nbfs:
 * Click nbfs:
 */

/**
 *
 * @author a
 */
public class Recepcionista extends Empleado
       
{

    public Recepcionista(String dni, String nombre, String apellidos, String usuario, String contraseña) {
        super(dni, nombre, apellidos, usuario, contraseña);
    }

    
    
    
    
    @Override
    public String getRol() 
    {
       return "Recepcionista";
               
    }

    
    
    
    
    
}
