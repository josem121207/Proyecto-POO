/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Administrador;

/**
 *
 * @author mathi
 */
public interface ControlRol {
    String PERSONAL  = "Gestion de Personal";
    String CANCHAS   = "Gestion de Canchas y Tarifas";
    String JUGADORES = "Gestion de Jugadores";
    String SERVICIOS = "Servicios y Paquetes";
    String RESERVAS  = "Reservas";
    String PARTIDOS  = "Partidos (inicio, cierre, incidencias)";
    String AGENDA    = "Agenda diaria de canchas";
    String REPORTES  = "Reportes Gerenciales";

    boolean tienePermiso(String opcion);
    String getRol();
}