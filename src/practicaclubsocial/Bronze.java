/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicaclubsocial;

import java.time.LocalDate;

/**
 *
 * @author Javier
 */
final public class Bronze extends Socio {

    private Club club;
    protected int idPadrino;

    public Bronze(int idCliente, String nombre, String apellidos, LocalDate fechaNacimiento, int puntosAcumulados, Gold gold, Club club) {
        super(idCliente, nombre, apellidos, fechaNacimiento, puntosAcumulados);
        idPadrino = gold.getIdCliente();
        gold.apadrinados.add(idCliente);
        this.club = club;
    }

    // para cuando eliminamos el padrino desde gold utilizamos este constructor
    public Bronze(int idCliente, String nombre, String apellidos, LocalDate fechaNacimiento, int puntosAcumulados) {
        super(idCliente, nombre, apellidos, fechaNacimiento, puntosAcumulados);
    }

    @Override
    public void sumarPuntos(double precioConsumiciones) {
        puntosAcumulados += (int) (precioConsumiciones * 0.1);

        if (this.puntosAcumulados >= 1000) {
            System.out.println("Tienes que hablar con el club para ascender a Silver!");
        }
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("El id de este cliente es: " + idCliente);
        System.out.println("El nombre de este cliente es: " + nombre);
        System.out.println("Los apellidos de este cliente es: " + apellidos);
        System.out.println("La fecha de nacimiento: " + fechaNacimiento);
        System.out.println("Tiene " + puntosAcumulados + " puntos acumulados");
        System.out.println("El id del apadrinado es: " + idPadrino);
    }

    @Override
    public void obtenerRegalo() {
        if (comprobarCumpleaños()) {
            System.out.println("Tienes un postre de regalo para tu próxima visita al restaurante del club");
        }
    }

    //para que muestre los datos de los socios de cada una de las listas en la clase club
    @Override
    public String toString() {
        return "Bronze{"
                + "idCliente=" + idCliente
                + ", nombre='" + nombre + '\''
                + ", apellidos='" + apellidos + '\''
                + ", fechaNacimiento=" + fechaNacimiento
                + ", puntosAcumulados=" + puntosAcumulados
                + ", idApadrinado=" + idPadrino
                + '}';
    }

    public Club getClub() {
        return club;
    }

    public int getIdPadrino() {
        return idPadrino;
    }
}

