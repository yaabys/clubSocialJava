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
final public class Silver extends Socio {

    private int aniosSocio;
    private Club club;

    public Silver(int idCliente, String nombre, String apellidos, LocalDate fechaNacimiento, int puntosAcumulados, int aniosSocio, Club club) {
        super(idCliente, nombre, apellidos, fechaNacimiento, puntosAcumulados);
        this.aniosSocio = aniosSocio;
        this.club = club;
    }
    @Override
    public void mostrarInformacion() {
        System.out.println("El id de este cliente es: " + idCliente);
        System.out.println("El nombre de este cliente es: " + nombre);
        System.out.println("Los apellidos de este cliente es: " + apellidos);
        System.out.println("La fecha de nacimiento: " + fechaNacimiento);
        System.out.println("Tiene " + puntosAcumulados + " puntos acumulados");
        System.out.println("Llevas " + aniosSocio + " años");
    }

    @Override
    public void sumarPuntos(double precioConsumiciones) {
            puntosAcumulados += (int) (precioConsumiciones * 0.15);
         
        if (this.puntosAcumulados >= 5000 && aniosSocio >= 3) {
            System.out.println("Tienes que hablar con el club para ascender gold!");
        }
    }

    @Override
    public void obtenerRegalo() {
        if (comprobarCumpleaños()) {
            System.out.println("Te regalamos un vale por un valor de un 50% de nuestro restaurante");
        }
    }

    public void sumarAniosSocio() {
        if (puntosAcumulados >= 5000 && aniosSocio >= 3) {
            System.out.println("Tienes que hablar con el club para ascender gold!");
        } else {
            aniosSocio++;
        }
        if (puntosAcumulados >= 5000 && aniosSocio >= 3) {
            System.out.println("Tienes que hablar con el club para ascender gold!");
        }
    }

    // para que muestre los datos de los socios de cada una de las listas en la clase club
    @Override
    public String toString() {
        return "Silver{"
                + "idCliente=" + idCliente
                + ", nombre='" + nombre + '\''
                + ", apellidos='" + apellidos + '\''
                + ", fechaNacimiento=" + fechaNacimiento
                + ", puntosAcumulados=" + puntosAcumulados
                + ", añosSocio=" + aniosSocio
                + '}';
    }

    public int getAniosSocio() {
        return aniosSocio;
    }

    public Club getClub() {
        return club;
    }

}
