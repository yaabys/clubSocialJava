/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicaclubsocial;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Javier
 */
final public class Gold extends Socio {

    List<Integer> apadrinados;
    

    public Gold(int idCliente, String nombre, String apellidos, LocalDate fechaNacimiento, int puntosAcumulados) {
        super(idCliente, nombre, apellidos, fechaNacimiento, puntosAcumulados);
        this.apadrinados = new ArrayList<>();
    }

    public Gold(int idCliente, String nombre, String apellidos, LocalDate fechaNacimiento, int puntosAcumulados,List<Integer> apadrinados) {
        super(idCliente, nombre, apellidos, fechaNacimiento, puntosAcumulados);
        this.apadrinados = new ArrayList<>();
    }
    
    public void eliminarApadrinado(Bronze bronze) {
        /* Con el -1 significa que le eliminamos de cualquier padrino */
        bronze.idPadrino = -1;

        int idApadrinado = bronze.getIdCliente();

        apadrinados.remove(Integer.valueOf(idApadrinado));

    }

    public void añadirApadrinado(Bronze bronze) {
        if (bronze.idPadrino == -1) {

            bronze.idPadrino = this.idCliente;

            int idApadrinado = bronze.getIdCliente();

            apadrinados.add(idApadrinado);
        }
    }

    public int getNumeroApadrinados() {
        return apadrinados.size();
    }
    
    @Override
    public void mostrarInformacion() {
        System.out.println("El id de este cliente es: " + idCliente);
        System.out.println("El nombre de este cliente es: " + nombre);
        System.out.println("Los apellidos de este cliente es: " + apellidos);
        System.out.println("La fecha de nacimiento: " + fechaNacimiento);
        System.out.println("Tiene " + puntosAcumulados + " puntos acumulados");
        System.out.println("Lista de apadrinados:");
        // mostrar listado de los ids a los que apadrina
        for (Integer idApadrinado : apadrinados) {
            System.out.println("  - " + idApadrinado);
        }
    }

    @Override
    public void sumarPuntos(double precioConsumiciones) {
        if (apadrinados.size() >= 10) {
            puntosAcumulados += (int) (precioConsumiciones * 0.30);
        } else {
            puntosAcumulados += (int) (precioConsumiciones * 0.25);
        }
        System.out.println("Puntos sumados y el total de puntos que tienes es: " + puntosAcumulados);
    }

    @Override
    public void obtenerRegalo() {
        if (comprobarCumpleaños()) {
            System.out.println("Tienes de regalo una cena gratis ");
        }
    }

    // para que muestre los datos de los socios de cada una de las listas en la clase club
    @Override
    public String toString() {
        return "Gold{"
                + "idCliente=" + idCliente
                + ", nombre='" + nombre + '\''
                + ", apellidos='" + apellidos + '\''
                + ", fechaNacimiento=" + fechaNacimiento
                + ", puntosAcumulados=" + puntosAcumulados
                + '}';
    }

    public List<Integer> getApadrinados() {
        return apadrinados;
    }

}
