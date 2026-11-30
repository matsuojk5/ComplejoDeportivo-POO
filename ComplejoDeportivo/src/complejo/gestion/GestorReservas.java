package complejo.gestion;

import complejo.modelo.Cancha;
import complejo.modelo.Cobrable;
import complejo.modelo.Jugador;
import complejo.modelo.Reserva;

public class GestorReservas {

    public static final int HORA_APERTURA = 8;
    public static final int HORA_CIERRE = 23;

    private Reserva[] reservas = new Reserva[500];
    private int cantidad = 0;

    public String crear(Jugador titular, Cancha cancha, int fecha, int hora, int duracion,
                        Jugador[] participantes, int cantidadParticipantes,
                        Cobrable[] items, int[] cantidades, int cantidadItems,
                        String recepcionista) {
        if (titular == null) {
            return "El jugador titular no está registrado";
        }
        if (cancha == null) {
            return "La cancha no existe";
        }
        if (!cancha.puedeReservarse()) {
            return "La cancha " + cancha.getCodigo() + " está En Mantenimiento y no puede reservarse";
        }
        if (fecha < 20000101 || fecha > 29991231) {
            return "La fecha debe tener el formato aaaammdd (ej: 20261130)";
        }
        if (duracion < 1 || duracion > 3) {
            return "La duración debe ser de 1 a 3 horas";
        }
        if (hora < HORA_APERTURA || hora + duracion > HORA_CIERRE) {
            return "Fuera del horario de atención (08:00 a 23:00): " + hora + ":00 a " + (hora + duracion) + ":00";
        }
        for (int i = 0; i < cantidad; i++) {
            Reserva r = reservas[i];
            if (r.seCruzaCon(cancha.getCodigo(), fecha, hora, duracion)) {
                return "La cancha " + cancha.getCodigo() + " ya está reservada de " + r.getHorario();
            }
        }
        int totalPersonas = cantidadParticipantes + 1;
        if (totalPersonas > cancha.getCapacidad()) {
            return "Hay " + totalPersonas + " participantes y la capacidad de la cancha "
                    + cancha.getCodigo() + " es " + cancha.getCapacidad();
        }
        for (int i = 0; i < cantidadItems; i++) {
            if (cantidades[i] <= 0) {
                return "La cantidad de " + items[i].getNombre() + " debe ser mayor a 0";
            }
            if (!items[i].hayStock(cantidades[i])) {
                return "No hay stock suficiente de " + items[i].getNombre();
            }
        }
        if (cantidad >= reservas.length) {
            return "No hay espacio para más reservas";
        }

        Reserva r = new Reserva(cancha, titular, fecha, hora, duracion, recepcionista);
        for (int i = 0; i < cantidadParticipantes; i++) {
            r.agregarParticipante(participantes[i]);
        }
        for (int i = 0; i < cantidadItems; i++) {
            items[i].descontarStock(cantidades[i]);
            r.agregarItem(items[i], cantidades[i]);
        }
        reservas[cantidad] = r;
        cantidad++;
        return "OK";
    }

    public Reserva buscar(int numero) {
        for (int i = 0; i < cantidad; i++) {
            if (reservas[i].getNumero() == numero) {
                return reservas[i];
            }
        }
        return null;
    }

    public String confirmar(int numero) {
        Reserva r = buscar(numero);
        if (r == null) {
            return "No existe la reserva " + numero;
        }
        return r.confirmar();
    }

    public String iniciar(int numero, String encargado) {
        Reserva r = buscar(numero);
        if (r == null) {
            return "No existe la reserva " + numero;
        }
        return r.iniciar(encargado);
    }

    public String finalizar(int numero, String encargado) {
        Reserva r = buscar(numero);
        if (r == null) {
            return "No existe la reserva " + numero;
        }
        return r.finalizar(encargado);
    }

    public String registrarIncidencia(int numero, String descripcion, double monto, String encargado) {
        Reserva r = buscar(numero);
        if (r == null) {
            return "No existe la reserva " + numero;
        }
        return r.registrarIncidencia(descripcion, monto, encargado);
    }

    public String cancelar(int numero, int horasAnticipacion) {
        Reserva r = buscar(numero);
        if (r == null) {
            return "No existe la reserva " + numero;
        }
        return r.cancelar(horasAnticipacion);
    }

    public Reserva reservaEn(String codigoCancha, int fecha, int hora) {
        for (int i = 0; i < cantidad; i++) {
            Reserva r = reservas[i];
            if (!r.getEstado().equals("Cancelada")
                    && r.getCancha().getCodigo().equals(codigoCancha)
                    && r.getFecha() == fecha
                    && hora >= r.getHoraInicio() && hora < r.getHoraFin()) {
                return r;
            }
        }
        return null;
    }

    public Reserva[] getReservas() {
        return reservas;
    }

    public int getCantidad() {
        return cantidad;
    }
}
