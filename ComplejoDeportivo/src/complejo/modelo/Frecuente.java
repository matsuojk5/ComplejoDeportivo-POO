package complejo.modelo;

public class Frecuente implements TipoJugador {

    private static double porcentaje = 10;

    @Override
    public double aplicarDescuento(double monto) {
        return monto * (1 - porcentaje / 100);
    }

    @Override
    public String getNombre() {
        return "Frecuente";
    }

    public static double getPorcentaje() {
        return porcentaje;
    }

    public static String setPorcentaje(double nuevo) {
        if (nuevo < 0 || nuevo > 100) {
            return "El descuento debe estar entre 0 y 100";
        }
        porcentaje = nuevo;
        return "OK";
    }
}
