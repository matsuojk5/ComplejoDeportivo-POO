package complejo.modelo;

public abstract class Cancha {

    protected String codigo;
    protected String nombre;
    protected int capacidad;
    protected double tarifaBase;
    protected String estado;

    public Cancha(String codigo, String nombre, int capacidad, double tarifaBase) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.tarifaBase = tarifaBase;
        this.estado = "Disponible";
    }

    public abstract double calcularTarifa(int hora);

    public abstract String getTipo();

    public boolean puedeReservarse() {
        return !estado.equals("En Mantenimiento");
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public double getTarifaBase() {
        return tarifaBase;
    }

    public void setTarifaBase(double tarifaBase) {
        this.tarifaBase = tarifaBase;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
