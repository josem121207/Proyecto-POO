/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Administrador;
import javax.swing.SwingUtilities;


/**
 *
 * @author mathi
 */

public class PruebaInterfaz {

    public static void main(String[] args) {
        GestionCanchas gc = new GestionCanchas();
        GestionJugador gj = new GestionJugador();
        GestionServicios gs = new GestionServicios();
        GestionEmpleados ge = new GestionEmpleados();
        GestionReservas gr = new GestionReservas(gc, gj, gs);

        gc.RegistrarCanchas(new Futbol5(1, 10, 80.0, "F5-01", "Fútbol 5", "Disponible"));
        gc.RegistrarCanchas(new Futbol5(2, 10, 80.0, "F5-02", "Fútbol 5", "Disponible"));
        gc.RegistrarCanchas(new Futbol7(3, 14, 120.0, "F7-01", "Fútbol 7", "Disponible"));
        gc.RegistrarCanchas(new Futbol7(4, 14, 120.0, "F7-02", "Fútbol 7", "En Mantenimiento"));
        gc.RegistrarCanchas(new Futbol11(5, 22, 250.0, "F11-01", "Fútbol 11", "Disponible"));

        gj.IngresarJugador(new JugadorFrecuente(71111111, 987654321, "Diego", "Salas", "diego@mail.com"));
        gj.IngresarJugador(new JugadorRegular(72222222, 912345678, "Kevin", "Torres", "kevin@mail.com"));
        gj.IngresarJugador(new JugadorRegular(73333333, 923456789, "Paolo", "Vargas", "paolo@mail.com"));
        gj.IngresarJugador(new JugadorRegular(74444444, 934567890, "Renato", "Medina", "renato@mail.com"));

        ge.IngresarEmpleados(new Administrador(70000001, "Carla", "Mendoza", "admin", "admin123", "Administrador"));
        ge.IngresarEmpleados(new Recepcionista(70000002, "Luis", "Paredes", "recep1", "recep123", "Recepcionista"));
        ge.IngresarEmpleados(new Recepcionista(70000003, "Ana", "Quispe", "recep2", "recep123", "Recepcionista"));
        ge.IngresarEmpleados(new EncargadoCancha(70000004, "Jorge", "Huaman", "encargado1", "enc123", "Encargado de Cancha"));
        ge.IngresarEmpleados(new EncargadoCancha(70000005, "Rosa", "Flores", "encargado2", "enc123", "Encargado de Cancha"));

        gs.IngresarServiciosAdicionales(new ServiciosAdicionales(1, 50, 10.0, "Alquiler de pelota"));
        gs.IngresarServiciosAdicionales(new ServiciosAdicionales(2, 30, 15.0, "Juego de chalecos"));
        gs.IngresarPaquetePromocional(new PaquetePromocional("Juego Nocturno",
                new ServiciosAdicionales[]{gs.BuscarServicio(1)}, 150));

        Empleados rec1 = ge.obtener(1);
        Empleados rec2 = ge.obtener(2);
        Empleados enc1 = ge.obtener(3);
        Empleados enc2 = ge.obtener(4);

        Reserva r1 = new Reserva(19, 2, "02/11/2026", gc.BuscarCancha(1), gj.BuscarJugador(71111111));
        r1.AgregarServicio(gs.BuscarServicio(1), 2);
        gr.RegistrarReserva(r1, rec1);
        gr.ConfirmarReserva(r1.getNro());
        gr.IniciarPartido(r1.getNro(), enc1);
        gr.FinalizarPartido(r1.getNro());

        Reserva r2 = new Reserva(10, 3, "27/11/2026", gc.BuscarCancha(5), gj.BuscarJugador(72222222));
        gr.RegistrarReserva(r2, rec1);
        gr.ConfirmarReserva(r2.getNro());

        Reserva r3 = new Reserva(17, 2, "27/11/2026", gc.BuscarCancha(3), gj.BuscarJugador(73333333));
        gr.RegistrarReserva(r3, rec2);
        gr.ConfirmarReserva(r3.getNro());
        gr.IniciarPartido(r3.getNro(), enc2);

        Reportes rep = new Reportes(gc, gr, ge, gj);
        ControlAcceso ca = new ControlAcceso(ge);

        SwingUtilities.invokeLater(() -> new VentanaLoginForm(ca, gc, gj, ge, gs, gr, rep).setVisible(true));
    }
}