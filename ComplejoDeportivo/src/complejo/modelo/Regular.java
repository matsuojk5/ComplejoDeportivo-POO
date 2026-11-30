package complejo.modelo;

public class Regular implements TipoJugador {

    @Override
    public double aplicarDescuento(double monto) {
        return monto;
    }

    @Override
    public String getNombre() {
        return "Regular";
    }
}
