/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package practicaclubsocial;

/**
 *
 * @author javie
 */

public interface IHermandad<T extends Socio> {

    void agregarMiembro(T miembro);

    double calcularMediaEdad();

    T obtenerMiembroMayorEdad();

    T obtenerMiembroMenorEdad();

    double calcularMediaPuntos();

    T obtenerMiembroConMasPuntos();

    T obtenerMiembroConMenosPuntos();

    T sortearGanador();

    void imprimirListadoCompleto();
}
