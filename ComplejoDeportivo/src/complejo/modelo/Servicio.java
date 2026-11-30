package complejo.modelo;

public class Servicio implements Cobrable {

    private String codigo;
    private String nombre;
    private double precioUnitario;
    private int stock;

    public Servicio(String codigo, String nombre, double precioUnitario, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioUnitario = precioUnitario;
        this.stock = stock;
    }

    @Override
    public String getCodigo() {
        return codigo;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public double getPrecio() {
        return precioUnitario;
    }

    @Override
    public boolean hayStock(int cantidad) {
        return cantidad <= stock;
    }

    @Override
    public void descontarStock(int cantidad) {
        stock = stock - cantidad;
    }

    @Override
    public void devolverStock(int cantidad) {
        stock = stock + cantidad;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre;
    }
}
