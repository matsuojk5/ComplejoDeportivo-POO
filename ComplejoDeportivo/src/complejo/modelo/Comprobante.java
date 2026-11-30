package complejo.modelo;

/**
 * RF07 - Comprobante de pago generado al cerrar una reserva.
 * Clase abstracta: cada tipo (Boleta o Factura) dice qué tipo es.
 *
 * @author a
 */
public abstract class Comprobante
{
    public static final double TASA_IGV = 0.18;
    private static int contador = 0;

    protected int numero;
    protected Reserva reserva;
    protected double alquiler;
    protected double descuento;
    protected double servicios;
    protected double incidencias;
    protected double subtotal;
    protected double igv;
    protected double total;
    protected double adelanto;
    protected double saldo;

    public Comprobante(Reserva reserva, double incidencias) {
        contador++;
        this.numero = contador;
        this.reserva = reserva;
        this.incidencias = reserva.getIncidencias() + incidencias;
    }

    public void calcular()
    {
        double alquilerSinDescuento = reserva.calcularAlquiler();
        alquiler = reserva.calcularAlquilerConDescuento();
        descuento = alquilerSinDescuento - alquiler;
        servicios = reserva.calcularServicios();
        subtotal = alquiler + servicios + incidencias;
        igv = subtotal * TASA_IGV;
        total = subtotal + igv;
        adelanto = reserva.getAdelanto();
        saldo = total - adelanto;
    }

    public abstract String getTipo();

    private double r(double numero) {
        return Math.round(numero * 100) / 100.0;
    }

    public String getDetalle()
    {
        String texto = getTipo().toUpperCase() + " N° " + numero + "\n";
        texto = texto + "Reserva N° " + reserva.getNumero() + " - " + reserva.getCancha().getTipo()
                + " " + reserva.getCancha().getCodigo() + " - " + reserva.getFechaTexto() + " " + reserva.getHorario() + "\n";
        texto = texto + "Cliente: " + reserva.getTitular().getNombreCompleto()
                + " (" + reserva.getTitular().getTipoNombre() + ")\n\n";
        texto = texto + "Alquiler de cancha (" + reserva.getDuracion() + " h): S/ " + r(alquiler + descuento) + "\n";
        texto = texto + "Descuento jugador frecuente: - S/ " + r(descuento) + "\n";
        for (int i = 0; i < reserva.getCantidadItems(); i++) {
            Cobrable item = reserva.getItems()[i];
            int cantidad = reserva.getCantidades()[i];
            texto = texto + item.getNombre() + " (" + cantidad + " x S/ " + r(item.getPrecio()) + "): S/ "
                    + r(item.getPrecio() * cantidad) + "\n";
        }
        texto = texto + "Cargos por incidencias: S/ " + r(incidencias) + "\n";
        texto = texto + "-----------------------------\n";
        texto = texto + "Subtotal: S/ " + r(subtotal) + "\n";
        texto = texto + "IGV (18%): S/ " + r(igv) + "\n";
        texto = texto + "TOTAL: S/ " + r(total) + "\n";
        texto = texto + "Adelanto pagado: - S/ " + r(adelanto) + "\n";
        texto = texto + "SALDO A PAGAR: S/ " + r(saldo);
        return texto;
    }

    public int getNumero()
    {
        return numero;
    }

    public Reserva getReserva()
    {
        return reserva;
    }

    public double getSubtotal()
    {
        return subtotal;
    }

    public double getIgv()
    {
        return igv;
    }

    public double getTotal()
    {
        return total;
    }

    public double getAdelanto()
    {
        return adelanto;
    }

    public double getSaldo()
    {
        return saldo;
    }
}
