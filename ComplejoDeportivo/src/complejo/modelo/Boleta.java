package complejo.modelo;

/**
 *
 * @author a
 */
public class Boleta extends Comprobante
{

    public Boleta(Reserva reserva, double incidencias) {
        super(reserva, incidencias);
    }

    @Override
    public String getTipo()
    {
        return "Boleta";
    }
}
