package complejo.modelo;

public class Jugador {

    public static final int RESERVAS_PARA_FRECUENTE = 5;

    private String dni;
    private String nombres;
    private String apellidos;
    private String telefono;
    private String correo;
    private int reservasFinalizadas;
    private TipoJugador tipo;

    public Jugador(String dni, String nombres, String apellidos, String telefono, String correo) {
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.correo = correo;
        this.reservasFinalizadas = 0;
        this.tipo = new Regular();
    }

    public void sumarReservaFinalizada() {
        reservasFinalizadas++;
        if (reservasFinalizadas >= RESERVAS_PARA_FRECUENTE) {
            tipo = new Frecuente();
        }
    }

    public double aplicarDescuento(double monto) {
        return tipo.aplicarDescuento(monto);
    }

    public String getTipoNombre() {
        return tipo.getNombre();
    }

    public TipoJugador getTipo() {
        return tipo;
    }

    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public int getReservasFinalizadas() {
        return reservasFinalizadas;
    }

    @Override
    public String toString() {
        return dni + " - " + getNombreCompleto();
    }
}
