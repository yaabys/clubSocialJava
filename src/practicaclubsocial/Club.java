/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicaclubsocial;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Javier
 */
public class Club {

    private final List<Bronze> listaBronze;
    private final List<Silver> listaSilver;
    private final List<Gold> listaGold;

    public Club() {
        this.listaBronze = new ArrayList<>();
        this.listaSilver = new ArrayList<>();
        this.listaGold = new ArrayList<>();

    }

    public List<Bronze> getListaBronze() {
        return listaBronze;
    }

    public List<Silver> getListaSilver() {
        return listaSilver;
    }

    public List<Gold> getListaGold() {
        return listaGold;
    }

    public void mostrarSociosBronze() {
        System.out.println("Lista de socios Bronze:");
        for (Bronze bronze : listaBronze) {
            System.out.println(bronze.toString());
        }
    }

    public void mostrarSociosSilver() {
        System.out.println("Lista de socios Silver:");
        for (Silver silver : listaSilver) {
            System.out.println(silver.toString());
        }
    }

    public void mostrarSociosGold() {
        System.out.println("Lista de socios Gold:");
        for (Gold gold : listaGold) {
            System.out.println(gold.toString());
        }
    }

    public void ascenderBronze(Bronze bronze, Club club) {

        if (bronze.getPuntosAcumulados() >= 1000) {
            club.getListaBronze().remove(bronze);
            club.getListaSilver().add(new Silver(bronze.getIdCliente(), bronze.getNombre(), bronze.getApellidos(), bronze.getFechaNacimiento(), 0, 0, club));
            System.out.println("Has ascendido a silver!");
        }
    }

    public void ascenderSilver(Silver silver,Club club) {

        if (silver.getPuntosAcumulados() >= 5000 && silver.getAniosSocio() >= 3) {
            club.getListaSilver().remove(silver);
            club.getListaGold().add(new Gold(silver.getIdCliente(), silver.getNombre(), silver.getApellidos(), silver.getFechaNacimiento(), 0));
            System.out.println("Has ascendido a gold!");
        }
    }
}
