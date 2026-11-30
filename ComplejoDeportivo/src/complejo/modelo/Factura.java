package complejo.modelo;

/**
 *
 * @author a
 */
public class Factura extends Comprobante
{
    private String ruc;
    private String razonSocial;

    public Factura(Reserva reserva, double incidencias, String ruc, String razonSocial) {
        super(reserva, incidencias);
        this.ruc = ruc;
        this.razonSocial = razonSocial;
    }

    @Override
    public String getTipo()
    {
        return "Factura";
    }

    @Override
    public String getDetalle()
    {
        return "RUC: " + ruc + "\nRazón social: " + razonSocial + "\n\n" + super.getDetalle();
    }

    public String getRuc()
    {
        return ruc;
    }

    public String getRazonSocial()
    {
        return razonSocial;
    }
}
