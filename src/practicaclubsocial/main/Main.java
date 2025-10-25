/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicaclubsocial.main;

import java.time.LocalDate;
import practicaclubsocial.*;

/**
 *
 * @author Javier
 */
public class Main {

    public static void main(String[] args) {

        Club club = new Club();

        // Agregar más socios al club
        Gold gold1 = new Gold(6, "Luis", "García", LocalDate.of(1995, 9, 18), 1500);
        club.getListaGold().add(gold1);

        Bronze bronze2 = new Bronze(11, "Elena", "Rodríguez", LocalDate.of(1988, 3, 12), 300, gold1, club);
        Bronze bronze1 = new Bronze(7, "Elena", "Rodríguez", LocalDate.of(1988, 3, 12), 300, gold1, club);
        club.getListaBronze().add(bronze1);
        club.getListaBronze().add(bronze2);

        Silver silver1 = new Silver(8, "Sofía", "López", LocalDate.of(1977, 12, 5), 4200, 1, club);
        club.getListaSilver().add(silver1);
        //Para comprobar que funciona comprobarCumpleaños()
        Silver silver2 = new Silver(9, "Paula", "Rodríguez", LocalDate.now(), 4200, 1, club);
        club.getListaSilver().add(silver2);

        // Mostrar listas de socios
        club.mostrarSociosGold();
        System.out.println("");
        club.mostrarSociosSilver();
        System.out.println("");
        club.mostrarSociosBronze();
        System.out.println("");

        // Prueba de métodos de los socios
        gold1.sumarPuntos(1000000);
        System.out.println("");
        bronze1.sumarPuntos(2000000);
        System.out.println("");
        silver1.sumarPuntos(3000000);
        System.out.println("");

        gold1.comprobarCumpleaños();
        System.out.println("");
        bronze1.comprobarCumpleaños();
        System.out.println("");
        silver1.comprobarCumpleaños();
        System.out.println("");
        //para verificar su cumple que es siempre now
        silver2.comprobarCumpleaños();
        System.out.println("");

        gold1.obtenerRegalo();
        System.out.println("");
        bronze1.obtenerRegalo();
        System.out.println("");
        silver1.obtenerRegalo();
        System.out.println("");
        silver2.obtenerRegalo();
        System.out.println("");
        club.ascenderBronze(bronze1, club);
        //club.ascenderSilver(silver2);

        // Mostrar listas de socios actualizadas
        club.mostrarSociosGold();
        System.out.println("");
        club.mostrarSociosSilver();
        System.out.println("");
        club.mostrarSociosBronze();
        System.out.println("");

        // Mostrar número de apadrinados antes de añadirlos
        System.out.println("Número de apadrinados antes de añadir: " + gold1.getNumeroApadrinados());

        // Crear un socio Bronze
        Bronze bronze1ProbarApadrinado = new Bronze(3, "Ana", "Martínez", LocalDate.of(1990, 7, 12), 700, gold1, club);
        club.getListaBronze().add(bronze1ProbarApadrinado);

        // Añadir apadrinado
        gold1.añadirApadrinado(bronze1ProbarApadrinado);

        // Mostrar número de apadrinados después de añadirlos
        System.out.println("Número de apadrinados después de añadir: " + gold1.getNumeroApadrinados());

        // Mostrar información del apadrinado
        System.out.println("Lista de apadrinados después de añadir: " + gold1.getApadrinados());

        // Eliminar apadrinado
        gold1.eliminarApadrinado(bronze1ProbarApadrinado);

        // Mostrar número de apadrinados después de eliminarlos
        System.out.println("Número de apadrinados después de eliminar: " + gold1.getNumeroApadrinados());

        System.out.println("------------------------------------------------------------------------------------------");
        System.out.println("------------------------------------------------------------------------------------------");
        System.out.println("------------------------------------------------------------------------------------------");

        // Hermandades
        Hermandad<Gold> hermandadGold = new Hermandad<>();
        Hermandad<Bronze> hermandadBronze = new Hermandad<>();
        Hermandad<Silver> hermandadSilver = new Hermandad<>();

        // Agregar miembros a las hermandades
        Gold goldHermandadPrueba = new Gold(1, "Juan", "Pérez", LocalDate.of(1990, 5, 15), 2000);
        hermandadGold.agregarMiembro(goldHermandadPrueba);

        Bronze bronzeHermandadPrueba = new Bronze(2, "María", "González", LocalDate.of(1985, 10, 25), 1500, goldHermandadPrueba, club);
        hermandadBronze.agregarMiembro(bronzeHermandadPrueba);

        Silver silverHermandadPrueba = new Silver(3, "Carlos", "Martínez", LocalDate.of(1983, 7, 12), 3000, 2, club);
        hermandadSilver.agregarMiembro(silverHermandadPrueba);

        // Prueba de métodos de la hermandad
        hermandadGold.calcularMediaEdad();
        hermandadBronze.calcularMediaPuntos();
        System.out.println("");
        hermandadSilver.obtenerMiembroMayorEdad();
        System.out.println("");
        hermandadGold.obtenerMiembroConMasPuntos();
        System.out.println("");
        hermandadSilver.sortearGanador();
        System.out.println("");

        // Imprimir listado completo de miembros
        hermandadGold.imprimirListadoCompleto();
        System.out.println("");
        hermandadBronze.imprimirListadoCompleto();
        System.out.println("");
        hermandadSilver.imprimirListadoCompleto();
        System.out.println("");
        
        
        
        
        //Lectura y escritura
        
        System.out.println("Lectura del archivo XML");
        System.out.println("------------------------------------------------------------");
        EscrituraXML.escribirClubEnXML(club, "club.xml");
        LecturaXML.leerClubDesdeXML();
    }
}
