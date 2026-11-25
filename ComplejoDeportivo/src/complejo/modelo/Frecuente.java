/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package complejo.modelo;

/**
 *
 * @author Matsuo
 */
public class Frecuente implements TipoJugador {
    
    @Override
    public double aplicarDescuento(double monto){
        return monto * 0.90;
    }
    
    @Override
    public String getNombre(){
        return "Frecuente";
    }
}
