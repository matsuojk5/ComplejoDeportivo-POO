package complejo.gestion;

import complejo.modelo.Empleado;

/*
 * Click nbfs:
 * Click nbfs:
 */

/**
 *
 * @author a
 */
public class GestorEmpleados {
    private Empleado[] empleados = new Empleado[50];
    
    
    private int cantidad=0;
    
    public int buscarpos(String dni)
    {
        for(int i =0; i < cantidad;i++)
        {
           if(empleados[i].getDni().equals(dni))
           {
             return i;  
           }
        }
        return -1;
   } 
   
   public String registrar(Empleado e)
   {
       if(e.getDni().length() != 8)
       {
           return "El DNI debe tener 8 dígitos";
       }
       if(cantidad >= empleados.length)
       {
           return "No hay espacio para mas empleados";
       }
       if(buscarpos(e.getDni()) != -1)
       {
           return "DNI duplicado";
       }
       for(int i =0; i< cantidad; i++)
       {
           if(empleados[i].getUsuario().equals(e.getUsuario()))
           {
               return "Usuario ya existe";
           }
       }
       empleados[cantidad]=e;
       cantidad++;
       return  "OK";
       
   }
    
   public String modificar(String dni,String nombre,String apellido)
   {
       int pos=buscarpos(dni);
       if(pos ==-1)
       {
           return "Empleado no encontrado";
                   
       }
       empleados[pos].setNombre(nombre);
       empleados[pos].setApellidos(apellido);
       return "OK";
   }
   
   public String eliminar(String dni)
   {
       int pos= buscarpos(dni); 
       if(pos == -1)
       {
          return "Empleado no encontrado";
       }
       for(int i=pos;i < cantidad -1;i++)
       {
           empleados[i]=empleados[i+1];
       }
       empleados[cantidad-1]= null;
       cantidad--;
       return "OK";
       
   }
   
   public String buscar(String dni)
   {
       int pos = buscarpos(dni);
       if(pos == -1)
       {
           return "Empleado no encontrado";

       }
       return empleados[pos].verinfo();
   }
   
   public String login(String usuario, String contraseña)
   {
       for(int i=0; i < cantidad;i++ )
       {
           if(empleados[i].validarAcceso(usuario, contraseña))
           {
               return empleados[i].getRol();
           }
       }
       return "Credenciales incorrectas";
   }
   
   public String listar()
   {
       if(cantidad ==0)
       {
           return "No hay empleados";
       }
       String texto="";
       for(int i =0; i< cantidad;i ++)
       {
           texto = texto + empleados[i].verinfo() + "\n\n";
       }
       return texto;
   }

   public Empleado[] getEmpleados()
   {
       return empleados;
   }

   public int getCantidad()
   {
       return cantidad;
   }
}
