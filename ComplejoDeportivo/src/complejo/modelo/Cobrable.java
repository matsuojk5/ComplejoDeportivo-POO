package complejo.modelo;

/**
 * Todo lo que se puede agregar a una reserva y cobrar:
 * un Servicio adicional o un Paquete promocional.
 * La reserva guarda un arreglo de Cobrable y no le importa cuál es cuál.
 */
public interface Cobrable {

    String getCodigo();

    String getNombre();

    double getPrecio();

    boolean hayStock(int cantidad);

    void descontarStock(int cantidad);

    void devolverStock(int cantidad);
}
