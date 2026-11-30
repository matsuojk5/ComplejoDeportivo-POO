package complejo.gestion;

import complejo.modelo.Jugador;

public class GestorJugadores {

    private Jugador[] jugadores = new Jugador[200];
    private int cantidad = 0;

    private int buscarPosicion(String dni) {
        for (int i = 0; i < cantidad; i++) {
            if (jugadores[i].getDni().equals(dni)) {
                return i;
            }
        }
        return -1;
    }

    private boolean soloNumeros(String texto) {
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    private String validarCampos(String dni, String nombres, String apellidos, String telefono, String correo) {
        if (dni.length() != 8 || !soloNumeros(dni)) {
            return "El DNI debe tener 8 dígitos";
        }
        if (nombres.trim().isEmpty()) {
            return "Los nombres son obligatorios";
        }
        if (apellidos.trim().isEmpty()) {
            return "Los apellidos son obligatorios";
        }
        if (telefono.length() != 9 || !soloNumeros(telefono)) {
            return "El teléfono debe tener 9 dígitos";
        }
        if (!correo.contains("@") || !correo.contains(".")) {
            return "El correo no es válido";
        }
        return "OK";
    }

    public String registrar(Jugador j) {
        String validacion = validarCampos(j.getDni(), j.getNombres(), j.getApellidos(), j.getTelefono(), j.getCorreo());
        if (!validacion.equals("OK")) {
            return validacion;
        }
        if (cantidad >= jugadores.length) {
            return "No hay espacio para más jugadores";
        }
        if (buscarPosicion(j.getDni()) != -1) {
            return "Ya existe un jugador con el DNI " + j.getDni();
        }
        jugadores[cantidad] = j;
        cantidad++;
        return "OK";
    }

    public Jugador buscar(String dni) {
        int pos = buscarPosicion(dni);
        if (pos == -1) {
            return null;
        }
        return jugadores[pos];
    }

    public String modificar(String dni, String nombres, String apellidos, String telefono, String correo) {
        Jugador j = buscar(dni);
        if (j == null) {
            return "No existe el jugador con DNI " + dni;
        }
        String validacion = validarCampos(dni, nombres, apellidos, telefono, correo);
        if (!validacion.equals("OK")) {
            return validacion;
        }
        j.setNombres(nombres);
        j.setApellidos(apellidos);
        j.setTelefono(telefono);
        j.setCorreo(correo);
        return "OK";
    }

    public String eliminar(String dni) {
        int pos = buscarPosicion(dni);
        if (pos == -1) {
            return "No existe el jugador con DNI " + dni;
        }
        for (int i = pos; i < cantidad - 1; i++) {
            jugadores[i] = jugadores[i + 1];
        }
        jugadores[cantidad - 1] = null;
        cantidad--;
        return "OK";
    }

    public Jugador[] getJugadores() {
        return jugadores;
    }

    public int getCantidad() {
        return cantidad;
    }
}
