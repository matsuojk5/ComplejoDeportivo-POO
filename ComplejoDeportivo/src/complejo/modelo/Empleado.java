package complejo.modelo;

/*
 * Click nbfs:
 * Click nbfs:
 */

/**
 *
 * @author a
 */
public abstract class Empleado {
    protected String dni;
    protected String  nombre;
    protected String apellidos;
    protected String usuario;
    protected String contraseña;

    public Empleado(String dni, String nombre, String apellidos, String usuario, String contraseña) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.usuario = usuario;
        this.contraseña = contraseña;
    }
    
    public boolean validarAcceso(String usuario,String contraseña)
    {
       return this.usuario.equals(usuario) && this.contraseña.equals(contraseña);
    }
           
          
    public String getDni()
    {
        return dni;
    }
    public String getNombre()
    {
        return nombre;
    }
    public String getApellidos()
    {
       return apellidos;
    }
    
    public void setNombre(String nombre)
    {
        this.nombre=nombre;
        
    }
    public void setApellidos(String apellidos)
    {
        this.apellidos=apellidos;
    }
    
    public abstract String getRol();
    
    
    public String verinfo()
    {
        return "DNI"+this.dni+"\nnombre"+this.nombre+"\napellido"+this.apellidos+"\nRol"+getRol();
    }

   public String getUsuario()
   {
       return  usuario;
   }
}
