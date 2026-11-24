package complejo.modelo;

public class CanchaF5 extends Cancha {

    public CanchaF5(String codigo, String nombre, int capacidad, double tarifaBase) {
        super(codigo, nombre, capacidad, tarifaBase);
    }

    @Override
    public double calcularTarifa(int hora) {
        if (hora >= 18) {
            return tarifaBase * 1.10;
        } else {
            return tarifaBase;
        }
    }

    @Override
    public String getTipo() {
        return "Fútbol 5";
    }
}
