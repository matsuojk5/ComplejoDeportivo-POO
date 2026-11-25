package complejo;

import complejo.modelo.*;
import complejo.gestion.GestorCanchas;

public class Main {

    public static void main(String[] args) {
        GestorCanchas g = new GestorCanchas();
        System.out.println(g.registrar(new CanchaF5("F5-01", "Norte", 10, 80)));
        System.out.println(g.registrar(new CanchaF7("F7-02", "Central", 14, 100)));
        System.out.println(g.registrar(new CanchaF7("F7-02", "Repetida", 14, 90)));
        System.out.println(g.modificar("F7-02", "Central", 14, 120, "En Mantenimiento"));
        Cancha c = g.buscar("F7-02");
        System.out.println(c.getEstado() + " / 19h: " + c.calcularTarifa(19) + " / reservable? " + c.puedeReservarse());
        System.out.println(g.eliminar("F5-01"));
        System.out.println(g.eliminar("F5-01"));
        System.out.println("Quedan: " + g.getCantidad());
    }
}