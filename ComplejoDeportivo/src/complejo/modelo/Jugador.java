/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package complejo.modelo;

/**
 *
 * @author Matsuo
 */
public class Jugador {
    
    private String dni;
    private String nombres;
    private String apellidos;
    private String telefono;
    private String correo;
    private int reservasFinalizadas;
    private TipoJugador tipo;

    public Jugador(String dni, String nombres, String apellidos, String telefono, String correo, int reservasFinalizadas, tipoJugador tipo) {
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.correo = correo;
        this.reservasFinalizadas = 0;
        this.tipo = new Regular();
    }
    
    
    
}
