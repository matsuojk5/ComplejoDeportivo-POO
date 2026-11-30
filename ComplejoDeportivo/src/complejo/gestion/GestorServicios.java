package complejo.gestion;

import complejo.modelo.Cobrable;
import complejo.modelo.Paquete;
import complejo.modelo.Servicio;

public class GestorServicios {

    private Servicio[] servicios = new Servicio[100];
    private int cantidadServicios = 0;

    private Paquete[] paquetes = new Paquete[50];
    private int cantidadPaquetes = 0;


    private int buscarPosicionServicio(String codigo) {
        for (int i = 0; i < cantidadServicios; i++) {
            if (servicios[i].getCodigo().equals(codigo)) {
                return i;
            }
        }
        return -1;
    }

    public String registrarServicio(Servicio s) {
        if (s.getCodigo().trim().isEmpty()) {
            return "El código es obligatorio";
        }
        if (s.getNombre().trim().isEmpty()) {
            return "El nombre es obligatorio";
        }
        if (s.getPrecioUnitario() <= 0) {
            return "El precio debe ser mayor a 0";
        }
        if (s.getStock() < 0) {
            return "El stock no puede ser negativo";
        }
        if (cantidadServicios >= servicios.length) {
            return "No hay espacio para más servicios";
        }
        if (buscarCobrable(s.getCodigo()) != null) {
            return "Ya existe un servicio o paquete con el código " + s.getCodigo();
        }
        servicios[cantidadServicios] = s;
        cantidadServicios++;
        return "OK";
    }

    public Servicio buscarServicio(String codigo) {
        int pos = buscarPosicionServicio(codigo);
        if (pos == -1) {
            return null;
        }
        return servicios[pos];
    }

    public String modificarServicio(String codigo, String nombre, double precio, int stock) {
        Servicio s = buscarServicio(codigo);
        if (s == null) {
            return "No existe el servicio " + codigo;
        }
        if (nombre.trim().isEmpty()) {
            return "El nombre es obligatorio";
        }
        if (precio <= 0) {
            return "El precio debe ser mayor a 0";
        }
        if (stock < 0) {
            return "El stock no puede ser negativo";
        }
        s.setNombre(nombre);
        s.setPrecioUnitario(precio);
        s.setStock(stock);
        return "OK";
    }

    public String eliminarServicio(String codigo) {
        int pos = buscarPosicionServicio(codigo);
        if (pos == -1) {
            return "No existe el servicio " + codigo;
        }
        for (int i = 0; i < cantidadPaquetes; i++) {
            if (paquetes[i].incluye(codigo)) {
                return "No se puede eliminar: el servicio está en el paquete " + paquetes[i].getNombre();
            }
        }
        for (int i = pos; i < cantidadServicios - 1; i++) {
            servicios[i] = servicios[i + 1];
        }
        servicios[cantidadServicios - 1] = null;
        cantidadServicios--;
        return "OK";
    }


    private int buscarPosicionPaquete(String codigo) {
        for (int i = 0; i < cantidadPaquetes; i++) {
            if (paquetes[i].getCodigo().equals(codigo)) {
                return i;
            }
        }
        return -1;
    }

    public String registrarPaquete(Paquete p) {
        if (p.getCodigo().trim().isEmpty()) {
            return "El código es obligatorio";
        }
        if (p.getNombre().trim().isEmpty()) {
            return "El nombre es obligatorio";
        }
        if (p.getPrecioPromocional() <= 0) {
            return "El precio promocional debe ser mayor a 0";
        }
        if (p.getCantidadServicios() == 0) {
            return "El paquete debe incluir al menos un servicio";
        }
        if (cantidadPaquetes >= paquetes.length) {
            return "No hay espacio para más paquetes";
        }
        if (buscarCobrable(p.getCodigo()) != null) {
            return "Ya existe un servicio o paquete con el código " + p.getCodigo();
        }
        paquetes[cantidadPaquetes] = p;
        cantidadPaquetes++;
        return "OK";
    }

    public Paquete buscarPaquete(String codigo) {
        int pos = buscarPosicionPaquete(codigo);
        if (pos == -1) {
            return null;
        }
        return paquetes[pos];
    }

    public String modificarPaquete(String codigo, String nombre, double precioPromocional, Servicio[] nuevos, int cantidadNuevos) {
        Paquete p = buscarPaquete(codigo);
        if (p == null) {
            return "No existe el paquete " + codigo;
        }
        if (nombre.trim().isEmpty()) {
            return "El nombre es obligatorio";
        }
        if (precioPromocional <= 0) {
            return "El precio promocional debe ser mayor a 0";
        }
        if (cantidadNuevos == 0) {
            return "El paquete debe incluir al menos un servicio";
        }
        p.setNombre(nombre);
        p.setPrecioPromocional(precioPromocional);
        p.quitarServicios();
        for (int i = 0; i < cantidadNuevos; i++) {
            p.agregarServicio(nuevos[i]);
        }
        return "OK";
    }

    public String eliminarPaquete(String codigo) {
        int pos = buscarPosicionPaquete(codigo);
        if (pos == -1) {
            return "No existe el paquete " + codigo;
        }
        for (int i = pos; i < cantidadPaquetes - 1; i++) {
            paquetes[i] = paquetes[i + 1];
        }
        paquetes[cantidadPaquetes - 1] = null;
        cantidadPaquetes--;
        return "OK";
    }


    public Cobrable buscarCobrable(String codigo) {
        Servicio s = buscarServicio(codigo);
        if (s != null) {
            return s;
        }
        return buscarPaquete(codigo);
    }

    public Servicio[] getServicios() {
        return servicios;
    }

    public int getCantidadServicios() {
        return cantidadServicios;
    }

    public Paquete[] getPaquetes() {
        return paquetes;
    }

    public int getCantidadPaquetes() {
        return cantidadPaquetes;
    }
}
