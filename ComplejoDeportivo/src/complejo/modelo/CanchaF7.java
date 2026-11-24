package complejo.modelo;

public class CanchaF7 extends Cancha {

    public CanchaF7(String codigo, String nombre, int capacidad, double tarifaBase) {
        super(codigo, nombre, capacidad, tarifaBase);
    }

    @Override
    public double calcularTarifa(int hora) {
        if (hora >= 18) {
            return tarifaBase * 1.15;
        } else {
            return tarifaBase;
        }
    }

    @Override
    public String getTipo() {
        return "Fútbol 7";
    }
}
