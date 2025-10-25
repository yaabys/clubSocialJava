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
public abstract class Socio {

    protected final int idCliente;
    protected final String nombre;
    protected final String apellidos;
    protected final LocalDate fechaNacimiento;
    protected int puntosAcumulados;

    private Gold gold;
    private Bronze bronze;
    private Silver silver;

    protected Socio(int idCliente, String nombre, String apellidos, LocalDate fechaNacimiento, int puntosAcumulados) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.fechaNacimiento = fechaNacimiento;
        this.puntosAcumulados = puntosAcumulados;
    }

    public boolean comprobarCumpleaños() {
        LocalDate hoy = LocalDate.now();
        boolean booleano;
        if (hoy.getMonth() == fechaNacimiento.getMonth() && hoy.getDayOfMonth() == fechaNacimiento.getDayOfMonth()) {;
            System.out.println("Es tu cumpleaños");
            booleano = true;
        } else {
            System.out.println("No es tu cumpleaños");
            booleano = false;
        }
        return booleano;
    }

    abstract void mostrarInformacion();

    abstract void sumarPuntos(double precioConsumiciones);

    abstract void obtenerRegalo();

    public int getIdCliente() {
        return idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public int getPuntosAcumulados() {
        return puntosAcumulados;
    }

}
