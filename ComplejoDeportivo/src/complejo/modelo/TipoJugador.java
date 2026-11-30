package complejo.modelo;

/**
 * Contrato de la "tarjeta" del jugador.
 * Cada tipo de jugador aplica su descuento a su manera (polimorfismo).
 */
public interface TipoJugador {

    double aplicarDescuento(double monto);

    String getNombre();
}
