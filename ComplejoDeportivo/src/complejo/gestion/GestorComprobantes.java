package complejo.gestion;

import complejo.modelo.Comprobante;
import complejo.modelo.Factura;
import complejo.modelo.Reserva;

/**
 *
 * @author a
 */
public class GestorComprobantes {
    private Comprobante[] comprobantes = new Comprobante[100];
    private int cantidad= 0;

    private boolean soloNumeros(String texto)
    {
        for(int i = 0; i < texto.length(); i++)
        {
            char c = texto.charAt(i);
            if(c < '0' || c > '9')
            {
                return false;
            }
        }
        return true;
    }

    public boolean yaFacturada(int numeroReserva)
    {
        for(int i = 0; i < cantidad; i++)
        {
            if(comprobantes[i].getReserva().getNumero() == numeroReserva)
            {
                return true;
            }
        }
        return false;
    }

    public String emitir(Comprobante c)
    {
        if(cantidad >= comprobantes.length)
        {
            return "No hay espacio para comprobantes";
        }
        Reserva r = c.getReserva();
        if(!r.getEstado().equals("Finalizada"))
        {
            return "Solo se emite comprobante de una reserva Finalizada";
        }
        if(yaFacturada(r.getNumero()))
        {
            return "La reserva " + r.getNumero() + " ya tiene comprobante";
        }
        if(c instanceof Factura f)
        {
            if(f.getRuc().length() != 11 || !soloNumeros(f.getRuc()))
            {
                return "El RUC debe tener 11 dígitos";
            }
            if(f.getRazonSocial().trim().isEmpty())
            {
                return "La razón social es obligatoria";
            }
        }
        c.calcular();
        comprobantes[cantidad]= c;
        cantidad++;
        return "OK";
    }

    public Comprobante buscar(int numero)
    {
        for(int i = 0; i < cantidad; i++)
        {
            if(comprobantes[i].getNumero() == numero)
            {
                return comprobantes[i];
            }
        }
        return null;
    }

    public Comprobante[] getComprobantes()
    {
        return comprobantes;
    }

    public int getCantidad()
    {
        return cantidad;
    }
}
