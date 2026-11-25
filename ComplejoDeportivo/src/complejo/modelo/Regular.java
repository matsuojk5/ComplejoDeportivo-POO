/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package complejo.modelo;

/**
 *
 * @author Matsuo
 */
public class Regular implements TipoJugador {
    
     @Override
     public double aplicarDescuento(double monto) 
     {
         return monto; 
     }
    
    @Override
    public String getNombre() {
        return "Regular";
    }
}
