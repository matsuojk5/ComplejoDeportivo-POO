package complejo.modelo;

public class Paquete implements Cobrable {

    private String codigo;
    private String nombre;
    private Servicio[] servicios = new Servicio[10];
    private int cantidadServicios = 0;
    private double precioPromocional;

    public Paquete(String codigo, String nombre, double precioPromocional) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioPromocional = precioPromocional;
    }

    public String agregarServicio(Servicio s) {
        if (cantidadServicios >= servicios.length) {
            return "El paquete ya tiene el máximo de servicios";
        }
        for (int i = 0; i < cantidadServicios; i++) {
            if (servicios[i].getCodigo().equals(s.getCodigo())) {
                return "El servicio ya está en el paquete";
            }
        }
        servicios[cantidadServicios] = s;
        cantidadServicios++;
        return "OK";
    }

    public void quitarServicios() {
        for (int i = 0; i < cantidadServicios; i++) {
            servicios[i] = null;
        }
        cantidadServicios = 0;
    }

    public boolean incluye(String codigoServicio) {
        for (int i = 0; i < cantidadServicios; i++) {
            if (servicios[i].getCodigo().equals(codigoServicio)) {
                return true;
            }
        }
        return false;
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
        return precioPromocional;
    }

    @Override
    public boolean hayStock(int cantidad) {
        for (int i = 0; i < cantidadServicios; i++) {
            if (!servicios[i].hayStock(cantidad)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void descontarStock(int cantidad) {
        for (int i = 0; i < cantidadServicios; i++) {
            servicios[i].descontarStock(cantidad);
        }
    }

    @Override
    public void devolverStock(int cantidad) {
        for (int i = 0; i < cantidadServicios; i++) {
            servicios[i].devolverStock(cantidad);
        }
    }

    public String getListaServicios() {
        String texto = "";
        for (int i = 0; i < cantidadServicios; i++) {
            if (i > 0) {
                texto = texto + ", ";
            }
            texto = texto + servicios[i].getNombre();
        }
        return texto;
    }

    public Servicio[] getServicios() {
        return servicios;
    }

    public int getCantidadServicios() {
        return cantidadServicios;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioPromocional() {
        return precioPromocional;
    }

    public void setPrecioPromocional(double precioPromocional) {
        this.precioPromocional = precioPromocional;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre;
    }
}
