package complejo.gestion;

import complejo.modelo.Cancha;

public class GestorCanchas {

    private Cancha[] canchas = new Cancha[50];
    private int cantidad = 0;

    private int buscarPosicion(String codigo) {
        for (int i = 0; i < cantidad; i++) {
            if (canchas[i].getCodigo().equals(codigo)) {
                return i;
            }
        }
        return -1;
    }

    private String validarCampos(String codigo, String nombre, int capacidad, double tarifaBase) {
        if (codigo.trim().isEmpty()) {
            return "El código es obligatorio";
        }
        if (nombre.trim().isEmpty()) {
            return "El nombre es obligatorio";
        }
        if (capacidad <= 0) {
            return "La capacidad debe ser mayor a 0";
        }
        if (tarifaBase <= 0) {
            return "La tarifa debe ser mayor a 0";
        }
        return "OK";
    }

    public String registrar(Cancha c) {
        String validacion = validarCampos(c.getCodigo(), c.getNombre(), c.getCapacidad(), c.getTarifaBase());
        if (!validacion.equals("OK")) {
            return validacion;
        }
        if (cantidad >= canchas.length) {
            return "No hay espacio para más canchas";
        }
        if (buscarPosicion(c.getCodigo()) != -1) {
            return "Ya existe una cancha con el código " + c.getCodigo();
        }
        canchas[cantidad] = c;
        cantidad++;
        return "OK";
    }

    public Cancha buscar(String codigo) {
        int pos = buscarPosicion(codigo);
        if (pos == -1) {
            return null;
        }
        return canchas[pos];
    }

    public String modificar(String codigo, String nombre, int capacidad, double tarifaBase, String estado) {
        Cancha c = buscar(codigo);
        if (c == null) {
            return "No existe la cancha " + codigo;
        }
        String validacion = validarCampos(codigo, nombre, capacidad, tarifaBase);
        if (!validacion.equals("OK")) {
            return validacion;
        }
        c.setNombre(nombre);
        c.setCapacidad(capacidad);
        c.setTarifaBase(tarifaBase);
        c.setEstado(estado);
        return "OK";
    }

    public String eliminar(String codigo) {
        int pos = buscarPosicion(codigo);
        if (pos == -1) {
            return "No existe la cancha " + codigo;
        }
        for (int i = pos; i < cantidad - 1; i++) {
            canchas[i] = canchas[i + 1];
        }
        canchas[cantidad - 1] = null;
        cantidad--;
        return "OK";
    }

    public Cancha[] getCanchas() {
        return canchas;
    }

    public int getCantidad() {
        return cantidad;
    }
}
