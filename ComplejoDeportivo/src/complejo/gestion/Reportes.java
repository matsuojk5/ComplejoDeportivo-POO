package complejo.gestion;

import complejo.modelo.Cancha;
import complejo.modelo.Empleado;
import complejo.modelo.Jugador;
import complejo.modelo.Paquete;
import complejo.modelo.Reserva;
import complejo.modelo.Servicio;

/**
 * RF08 - Reportes gerenciales. Cada método devuelve las filas para mostrar en una JTable.
 * Todo se calcula recorriendo los arreglos de objetos.
 */
public class Reportes {

    private static int cantidadDias(int desde, int hasta) {
        return hasta - desde + 1;
    }

    private static double redondear(double numero) {
        return Math.round(numero * 100) / 100.0;
    }

    public static Object[][] ocupacionPorCancha(int desde, int hasta) {
        int dias = cantidadDias(desde, hasta);
        int horasPorDia = GestorReservas.HORA_CIERRE - GestorReservas.HORA_APERTURA;
        int horasDisponibles = dias * horasPorDia;

        Cancha[] canchas = Sistema.canchas.getCanchas();
        Reserva[] reservas = Sistema.reservas.getReservas();
        Object[][] filas = new Object[Sistema.canchas.getCantidad() + 1][];
        int totalHoras = 0;

        for (int i = 0; i < Sistema.canchas.getCantidad(); i++) {
            int horas = 0;
            for (int k = 0; k < Sistema.reservas.getCantidad(); k++) {
                Reserva r = reservas[k];
                if (!r.getEstado().equals("Cancelada")
                        && r.getCancha().getCodigo().equals(canchas[i].getCodigo())
                        && r.getFecha() >= desde && r.getFecha() <= hasta) {
                    horas = horas + r.getDuracion();
                }
            }
            totalHoras = totalHoras + horas;
            double porcentaje = redondear(horas * 100.0 / horasDisponibles);
            filas[i] = new Object[]{canchas[i].getCodigo(), canchas[i].getNombre(), horas, horasDisponibles, porcentaje + " %"};
        }
        double porcentajeTotal = redondear(totalHoras * 100.0 / (horasDisponibles * Sistema.canchas.getCantidad()));
        filas[Sistema.canchas.getCantidad()] = new Object[]{"TOTAL", "", totalHoras,
            horasDisponibles * Sistema.canchas.getCantidad(), porcentajeTotal + " %"};
        return filas;
    }

    public static Object[][] productividadPersonal() {
        Empleado[] empleados = Sistema.empleados.getEmpleados();
        Reserva[] reservas = Sistema.reservas.getReservas();
        Object[][] filas = new Object[Sistema.empleados.getCantidad() + 1][];
        int totalRegistradas = 0;
        int totalSupervisados = 0;

        for (int i = 0; i < Sistema.empleados.getCantidad(); i++) {
            Empleado e = empleados[i];
            int registradas = 0;
            int supervisados = 0;
            for (int k = 0; k < Sistema.reservas.getCantidad(); k++) {
                if (reservas[k].getRecepcionista().equals(e.getUsuario())) {
                    registradas++;
                }
                if (reservas[k].getEncargado().equals(e.getUsuario())) {
                    supervisados++;
                }
            }
            totalRegistradas = totalRegistradas + registradas;
            totalSupervisados = totalSupervisados + supervisados;
            filas[i] = new Object[]{e.getNombre() + " " + e.getApellidos(), e.getRol(), registradas, supervisados};
        }
        filas[Sistema.empleados.getCantidad()] = new Object[]{"TOTAL", "", totalRegistradas, totalSupervisados};
        return filas;
    }

    public static Object[][] topJugadores() {
        int n = Sistema.jugadores.getCantidad();
        Jugador[] copia = new Jugador[n];
        for (int i = 0; i < n; i++) {
            copia[i] = Sistema.jugadores.getJugadores()[i];
        }
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (copia[j].getReservasFinalizadas() < copia[j + 1].getReservasFinalizadas()) {
                    Jugador aux = copia[j];
                    copia[j] = copia[j + 1];
                    copia[j + 1] = aux;
                }
            }
        }
        int limite = n;
        if (limite > 10) {
            limite = 10;
        }
        Object[][] filas = new Object[limite + 1][];
        int total = 0;
        for (int i = 0; i < limite; i++) {
            filas[i] = new Object[]{i + 1, copia[i].getDni(), copia[i].getNombreCompleto(),
                copia[i].getReservasFinalizadas(), copia[i].getTipoNombre()};
            total = total + copia[i].getReservasFinalizadas();
        }
        filas[limite] = new Object[]{"TOTAL", "", "", total, ""};
        return filas;
    }

    public static Object[][] ingresos(int desde, int hasta) {
        Reserva[] reservas = Sistema.reservas.getReservas();
        int cuenta = 0;
        for (int k = 0; k < Sistema.reservas.getCantidad(); k++) {
            Reserva r = reservas[k];
            if (r.getEstado().equals("Finalizada") && r.getFecha() >= desde && r.getFecha() <= hasta) {
                cuenta++;
            }
        }
        Object[][] filas = new Object[cuenta + 1][];
        double totalAlquiler = 0, totalServicios = 0, totalPaquetes = 0;
        int f = 0;
        for (int k = 0; k < Sistema.reservas.getCantidad(); k++) {
            Reserva r = reservas[k];
            if (r.getEstado().equals("Finalizada") && r.getFecha() >= desde && r.getFecha() <= hasta) {
                double alquiler = r.calcularAlquilerConDescuento();
                double servicios = 0;
                double paquetes = 0;
                for (int i = 0; i < r.getCantidadItems(); i++) {
                    double monto = r.getItems()[i].getPrecio() * r.getCantidades()[i];
                    if (r.getItems()[i] instanceof Paquete) {
                        paquetes = paquetes + monto;
                    } else if (r.getItems()[i] instanceof Servicio) {
                        servicios = servicios + monto;
                    }
                }
                totalAlquiler = totalAlquiler + alquiler;
                totalServicios = totalServicios + servicios;
                totalPaquetes = totalPaquetes + paquetes;
                filas[f] = new Object[]{r.getNumero(), r.getFechaTexto(), r.getCancha().getCodigo(),
                    redondear(alquiler), redondear(servicios), redondear(paquetes),
                    redondear(alquiler + servicios + paquetes)};
                f++;
            }
        }
        filas[cuenta] = new Object[]{"TOTAL", "", "", redondear(totalAlquiler), redondear(totalServicios),
            redondear(totalPaquetes), redondear(totalAlquiler + totalServicios + totalPaquetes)};
        return filas;
    }
}
