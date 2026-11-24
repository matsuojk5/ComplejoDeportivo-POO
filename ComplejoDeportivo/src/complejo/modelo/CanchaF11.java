package complejo.modelo;

public class CanchaF11 extends Cancha {

    public CanchaF11(String codigo, String nombre, int capacidad, double tarifaBase) {
        super(codigo, nombre, capacidad, tarifaBase);
    }

    @Override
    public double calcularTarifa(int hora) {
        if (hora >= 18) {
            return tarifaBase * 1.20;
        } else {
            return tarifaBase;
        }
    }

    @Override
    public String getTipo() {
        return "Fútbol 11";
    }
}
