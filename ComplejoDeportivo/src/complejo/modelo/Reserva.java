package complejo.modelo;

/**
 * RF05 / RF06 - Una reserva de cancha y su flujo de estados:
 * Pendiente -> Confirmada -> En Juego -> Finalizada   (o Cancelada)
 */
public class Reserva {

    private static int contador = 0;

    private int numero;
    private Cancha cancha;
    private Jugador titular;
    private int fecha;
    private int horaInicio;
    private int duracion;

    private Jugador[] participantes = new Jugador[30];
    private int cantidadParticipantes = 0;

    private Cobrable[] items = new Cobrable[10];
    private int[] cantidades = new int[10];
    private int cantidadItems = 0;

    private String estado;
    private String[] historial = new String[20];
    private int cantidadHistorial = 0;

    private double adelanto = 0;
    private double incidencias = 0;
    private boolean adelantoDevuelto = false;
    private String recepcionista;
    private String encargado = "";

    public Reserva(Cancha cancha, Jugador titular, int fecha, int horaInicio, int duracion, String recepcionista) {
        contador++;
        this.numero = contador;
        this.cancha = cancha;
        this.titular = titular;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracion = duracion;
        this.recepcionista = recepcionista;
        this.estado = "Pendiente";
        agregarHistorial("Creada por " + recepcionista + " (Pendiente)");
    }

    public void agregarParticipante(Jugador j) {
        if (cantidadParticipantes < participantes.length) {
            participantes[cantidadParticipantes] = j;
            cantidadParticipantes++;
        }
    }

    public void agregarItem(Cobrable item, int cantidad) {
        if (cantidadItems < items.length) {
            items[cantidadItems] = item;
            cantidades[cantidadItems] = cantidad;
            cantidadItems++;
        }
    }

    private void agregarHistorial(String texto) {
        if (cantidadHistorial < historial.length) {
            historial[cantidadHistorial] = texto;
            cantidadHistorial++;
        }
    }

    public int getHoraFin() {
        return horaInicio + duracion;
    }

    public boolean seCruzaCon(String codigoCancha, int otraFecha, int otraHora, int otraDuracion) {
        if (estado.equals("Cancelada") || estado.equals("Finalizada")) {
            return false;
        }
        if (!cancha.getCodigo().equals(codigoCancha) || fecha != otraFecha) {
            return false;
        }
        int otraFin = otraHora + otraDuracion;
        return horaInicio < otraFin && otraHora < getHoraFin();
    }

    public double calcularAlquiler() {
        double total = 0;
        for (int h = horaInicio; h < getHoraFin(); h++) {
            total = total + cancha.calcularTarifa(h);
        }
        return total;
    }

    public double calcularAlquilerConDescuento() {
        return titular.aplicarDescuento(calcularAlquiler());
    }

    public double calcularServicios() {
        double total = 0;
        for (int i = 0; i < cantidadItems; i++) {
            total = total + items[i].getPrecio() * cantidades[i];
        }
        return total;
    }


    private boolean estaCerrada() {
        return estado.equals("Finalizada") || estado.equals("Cancelada");
    }

    public String confirmar() {
        if (!estado.equals("Pendiente")) {
            return "Solo se puede confirmar una reserva Pendiente (estado actual: " + estado + ")";
        }
        adelanto = calcularAlquilerConDescuento() * 0.50;
        estado = "Confirmada";
        agregarHistorial("Confirmada con adelanto de S/ " + redondear(adelanto));
        return "OK";
    }

    public String iniciar(String usuarioEncargado) {
        if (!estado.equals("Confirmada")) {
            return "Solo se puede iniciar una reserva Confirmada (estado actual: " + estado + ")";
        }
        estado = "En Juego";
        encargado = usuarioEncargado;
        cancha.setEstado("Ocupada");
        agregarHistorial("En Juego (inició " + usuarioEncargado + ")");
        return "OK";
    }

    public String finalizar(String usuarioEncargado) {
        if (!estado.equals("En Juego")) {
            return "Solo se puede finalizar una reserva En Juego (estado actual: " + estado + ")";
        }
        estado = "Finalizada";
        cancha.setEstado("Disponible");
        titular.sumarReservaFinalizada();
        agregarHistorial("Finalizada (cerró " + usuarioEncargado + ")");
        return "OK";
    }

    public String registrarIncidencia(String descripcion, double monto, String usuarioEncargado) {
        if (!estado.equals("En Juego")) {
            return "Solo se registran incidencias durante el partido (estado actual: " + estado + ")";
        }
        if (descripcion.equals("")) {
            return "Escribe la descripción de la incidencia";
        }
        if (monto < 0) {
            return "El cargo no puede ser negativo";
        }
        incidencias = incidencias + monto;
        agregarHistorial("Incidencia: " + descripcion + " - cargo S/ " + redondear(monto) + " (registró " + usuarioEncargado + ")");
        return "OK";
    }

    public double getIncidencias() {
        return incidencias;
    }

    public String cancelar(int horasAnticipacion) {
        if (estaCerrada()) {
            return "La reserva ya está " + estado + " y no se puede modificar";
        }
        if (estado.equals("En Juego")) {
            return "No se puede cancelar una reserva que ya está En Juego";
        }
        for (int i = 0; i < cantidadItems; i++) {
            items[i].devolverStock(cantidades[i]);
        }
        estado = "Cancelada";
        if (horasAnticipacion >= 24) {
            adelantoDevuelto = true;
            agregarHistorial("Cancelada con " + horasAnticipacion + " h de anticipación: se devuelve el adelanto");
        } else {
            agregarHistorial("Cancelada con " + horasAnticipacion + " h de anticipación: adelanto retenido");
        }
        return "OK";
    }

    private double redondear(double numero) {
        return Math.round(numero * 100) / 100.0;
    }

    public String getHistorialTexto() {
        String texto = "Reserva N° " + numero + "\n\n";
        for (int i = 0; i < cantidadHistorial; i++) {
            texto = texto + (i + 1) + ". " + historial[i] + "\n";
        }
        return texto;
    }

    public String getHorario() {
        return horaInicio + ":00 - " + getHoraFin() + ":00";
    }

    public String getFechaTexto() {
        int anio = fecha / 10000;
        int mes = (fecha / 100) % 100;
        int dia = fecha % 100;
        return dia + "/" + mes + "/" + anio;
    }

    public int getNumero() {
        return numero;
    }

    public Cancha getCancha() {
        return cancha;
    }

    public Jugador getTitular() {
        return titular;
    }

    public int getFecha() {
        return fecha;
    }

    public int getHoraInicio() {
        return horaInicio;
    }

    public int getDuracion() {
        return duracion;
    }

    public int getCantidadParticipantes() {
        return cantidadParticipantes;
    }

    public Jugador[] getParticipantes() {
        return participantes;
    }

    public Cobrable[] getItems() {
        return items;
    }

    public int[] getCantidades() {
        return cantidades;
    }

    public int getCantidadItems() {
        return cantidadItems;
    }

    public String getEstado() {
        return estado;
    }

    public double getAdelanto() {
        return adelanto;
    }

    public boolean isAdelantoDevuelto() {
        return adelantoDevuelto;
    }

    public String getRecepcionista() {
        return recepcionista;
    }

    public String getEncargado() {
        return encargado;
    }
}
