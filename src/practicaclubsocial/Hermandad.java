/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicaclubsocial;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Hermandad<T extends Socio> implements IHermandad<T> {

    private final List<T> miembros;

    public Hermandad() {
        this.miembros = new ArrayList<>();
    }

    @Override
    public void agregarMiembro(T miembro) {
        miembros.add(miembro);
    }

    @Override
    public double calcularMediaEdad() {
        if (miembros.isEmpty()) {
            System.out.println("La hermandad no tiene miembros.");
            return 0.0;
        }
        double sumaEdades = 0.0;
        for (T miembro : miembros) {
            sumaEdades += calcularEdad(miembro.getFechaNacimiento());
        }
        double mediaEdad = sumaEdades / miembros.size();
        System.out.println("La media de edad de los miembros es: " + mediaEdad);
        return mediaEdad;
    }

    @Override
    public T obtenerMiembroMayorEdad() {
        if (miembros.isEmpty()) {
            System.out.println("La hermandad no tiene miembros.");
            return null;
        }
        T mayorEdad = miembros.get(0);
        for (T miembro : miembros) {
            if (miembro.getFechaNacimiento().isBefore(mayorEdad.getFechaNacimiento())) {
                mayorEdad = miembro;
            }
        }
        System.out.println("El miembro de mayor edad es: " + mayorEdad);
        return mayorEdad;
    }

    @Override
    public T obtenerMiembroMenorEdad() {
        if (miembros.isEmpty()) {
            System.out.println("La hermandad no tiene miembros.");
            return null;
        }
        T menorEdad = miembros.get(0);
        for (T miembro : miembros) {
            if (miembro.getFechaNacimiento().isAfter(menorEdad.getFechaNacimiento())) {
                menorEdad = miembro;
            }
        }
        System.out.println("El miembro de menor edad es: " + menorEdad);
        return menorEdad;
    }

    @Override
    public double calcularMediaPuntos() {
        if (miembros.isEmpty()) {
            System.out.println("La hermandad no tiene miembros.");
            return 0.0;
        }
        double sumaPuntos = 0.0;
        for (T miembro : miembros) {
            sumaPuntos += miembro.getPuntosAcumulados();
        }
        double mediaPuntos = sumaPuntos / miembros.size();
        System.out.println("La media de puntos de los miembros es: " + mediaPuntos);
        return mediaPuntos;
    }

    @Override
    public T obtenerMiembroConMasPuntos() {
        if (miembros.isEmpty()) {
            System.out.println("La hermandad no tiene miembros.");
            return null;
        }
        T maxPuntos = miembros.get(0);
        for (T miembro : miembros) {
            if (miembro.getPuntosAcumulados() > maxPuntos.getPuntosAcumulados()) {
                maxPuntos = miembro;
            }
        }
        System.out.println("El miembro con más puntos es: " + maxPuntos);
        return maxPuntos;
    }

    @Override
    public T obtenerMiembroConMenosPuntos() {
        if (miembros.isEmpty()) {
            System.out.println("La hermandad no tiene miembros.");
            return null;
        }
        T minPuntos = miembros.get(0);
        for (T miembro : miembros) {
            if (miembro.getPuntosAcumulados() < minPuntos.getPuntosAcumulados()) {
                minPuntos = miembro;
            }
        }
        System.out.println("El miembro con menos puntos es: " + minPuntos);
        return minPuntos;
    }

    @Override
    public T sortearGanador() {
        if (miembros.isEmpty()) {
            System.out.println("La hermandad no tiene miembros.");
            return null;
        }
        Random random = new Random();
        int indiceGanador = random.nextInt(miembros.size());
        T ganador = miembros.get(indiceGanador);
        System.out.println("El ganador del sorteo es: " + ganador);
        return ganador;
    }

    private int calcularEdad(LocalDate fechaNacimiento) {
        LocalDate fechaActual = LocalDate.now();
        int edad = fechaActual.getYear() - fechaNacimiento.getYear();
        if (fechaNacimiento.getMonthValue() > fechaActual.getMonthValue()
                || (fechaNacimiento.getMonthValue() == fechaActual.getMonthValue()
                && fechaNacimiento.getDayOfMonth() > fechaActual.getDayOfMonth())) {
            edad--;
        }
        return edad;
    }

    @Override
    public void imprimirListadoCompleto() {
        if (miembros.isEmpty()) {
            System.out.println("La hermandad no tiene miembros.");
            return;
        }
        System.out.println("Listado completo de miembros de la hermandad:");
        for (T miembro : miembros) {
            System.out.println(miembro);
        }
    }

}
