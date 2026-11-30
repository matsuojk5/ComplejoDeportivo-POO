package complejo.gestion;

import complejo.modelo.Administrador;
import complejo.modelo.Boleta;
import complejo.modelo.CanchaF11;
import complejo.modelo.CanchaF5;
import complejo.modelo.CanchaF7;
import complejo.modelo.EncargadoCancha;
import complejo.modelo.Cobrable;
import complejo.modelo.Jugador;
import complejo.modelo.Paquete;
import complejo.modelo.Recepcionista;
import complejo.modelo.Servicio;

/**
 * Un solo gestor de cada tipo para TODO el programa.
 * Todas las ventanas usan estos mismos objetos, así comparten los mismos arreglos.
 * (Cada integrante agrega aquí la línea de su gestor.)
 */
public class Sistema {

    public static GestorEmpleados empleados = new GestorEmpleados();
    public static GestorComprobantes comprobantes = new GestorComprobantes();

    public static GestorCanchas canchas = new GestorCanchas();
    public static GestorJugadores jugadores = new GestorJugadores();
    public static GestorServicios servicios = new GestorServicios();

    public static GestorReservas reservas = new GestorReservas();

    public static String usuarioActual = "admin";

    private static boolean datosCargados = false;

    public static void cargarDatosPrueba() {
        if (datosCargados) {
            return;
        }
        datosCargados = true;

        empleados.registrar(new Administrador("00000000", "Admin", "Principal", "admin", "123"));
        empleados.registrar(new Recepcionista("11111111", "Rosa", "Medina", "recepcion", "123"));
        empleados.registrar(new EncargadoCancha("22222222", "Pedro", "Salas", "encargado", "123"));

        canchas.registrar(new CanchaF5("F5-01", "Cancha Norte", 10, 80));
        canchas.registrar(new CanchaF7("F7-01", "Cancha Central", 14, 120));
        canchas.registrar(new CanchaF7("F7-02", "Cancha Sur", 14, 110));
        canchas.registrar(new CanchaF11("F11-01", "Estadio Principal", 22, 250));

        jugadores.registrar(new Jugador("45678912", "Carlos", "Ramírez Soto", "987654321", "carlos@gmail.com"));
        jugadores.registrar(new Jugador("71234567", "Lucía", "Fernández Paz", "912345678", "lucia@gmail.com"));
        Jugador frecuente = new Jugador("40123456", "Jorge", "Quispe Rojas", "955111222", "jorge@gmail.com");
        for (int i = 0; i < 5; i++) {
            frecuente.sumarReservaFinalizada();
        }
        jugadores.registrar(frecuente);

        Servicio pelota = new Servicio("S01", "Alquiler de pelota", 5, 20);
        Servicio chalecos = new Servicio("S02", "Juego de chalecos", 10, 15);
        Servicio arbitro = new Servicio("S03", "Servicio de árbitro", 40, 5);
        Servicio duchas = new Servicio("S04", "Uso de duchas", 3, 50);
        servicios.registrarServicio(pelota);
        servicios.registrarServicio(chalecos);
        servicios.registrarServicio(arbitro);
        servicios.registrarServicio(duchas);

        Paquete nocturno = new Paquete("P01", "Juego Nocturno", 45);
        nocturno.agregarServicio(pelota);
        nocturno.agregarServicio(chalecos);
        nocturno.agregarServicio(arbitro);
        servicios.registrarPaquete(nocturno);

        Paquete torneo = new Paquete("P02", "Torneo de Fin de Semana", 50);
        torneo.agregarServicio(pelota);
        torneo.agregarServicio(chalecos);
        torneo.agregarServicio(arbitro);
        torneo.agregarServicio(duchas);
        servicios.registrarPaquete(torneo);

        Jugador carlos = jugadores.buscar("45678912");
        Jugador lucia = jugadores.buscar("71234567");
        Jugador jorge = jugadores.buscar("40123456");
        Jugador[] grupo = {lucia, jorge};
        Cobrable[] conPelota = {pelota};
        int[] uno = {1};
        Cobrable[] conPaquete = {nocturno};

        reservas.crear(carlos, canchas.buscar("F7-01"), 20261128, 19, 2, grupo, 2, conPaquete, uno, 1, "recepcion");
        reservas.confirmar(1);
        reservas.iniciar(1, "encargado");
        reservas.finalizar(1, "encargado");

        reservas.crear(jorge, canchas.buscar("F5-01"), 20261129, 10, 1, grupo, 0, conPelota, uno, 1, "recepcion");
        reservas.confirmar(2);
        reservas.iniciar(2, "encargado");
        reservas.finalizar(2, "encargado");

        comprobantes.emitir(new Boleta(reservas.buscar(1), 0));

        reservas.crear(lucia, canchas.buscar("F7-01"), 20261130, 19, 2, grupo, 1, conPelota, uno, 1, "recepcion");
        reservas.confirmar(3);

        reservas.crear(carlos, canchas.buscar("F11-01"), 20261130, 20, 2, grupo, 2, new Cobrable[0], new int[0], 0, "recepcion");
    }
}
