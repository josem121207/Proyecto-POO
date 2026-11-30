/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Administrador;

/**
 *
 * @author mathi
 */

public class Agenda {

    public static final int HORA_INICIO = 8;   
    public static final int HORA_FIN = 23;     

    private GestionReservas gr;

    public Agenda(GestionReservas gr) {
        this.gr = gr;
    }

    public String[][] tablaDia(Cancha c, Fecha dia) {
        int filas = HORA_FIN - HORA_INICIO;
        String[][] tabla = new String[filas][3];
        for (int k = 0; k < filas; k++) {
            int hora = HORA_INICIO + k;
            tabla[k][0] = (hora < 10 ? "0" : "") + hora + ":00";
            if (c.getEstado().equals("En Mantenimiento")) {
                tabla[k][1] = "En mantenimiento";
                tabla[k][2] = "-";
            } else {
                Reserva r = reservaQueCubre(c, dia, hora);
                if (r == null) {
                    tabla[k][1] = "Libre";
                    tabla[k][2] = "-";
                } else {
                    tabla[k][1] = "Ocupada";
                    tabla[k][2] = String.valueOf(r.getNro());
                }
            }
        }
        return tabla;
    }

    public int horasLibres(Cancha c, Fecha dia) {
        String[][] tabla = tablaDia(c, dia);
        int libres = 0;
        for (int k = 0; k < tabla.length; k++) {
            if (tabla[k][1].equals("Libre")) {
                libres++;
            }
        }
        return libres;
    }

    private Reserva reservaQueCubre(Cancha c, Fecha dia, int hora) {
        for (int i = 0; i < gr.getCantidad(); i++) {
            Reserva r = gr.obtener(i);
            Fecha f = Fecha.desdeTexto(r.getFecha());
            boolean mismoDia = f != null && f.valor() == dia.valor();
            boolean mismaCancha = r.getCancha().getCod() == c.getCod();
            boolean activa = !r.esCancelada();
            boolean cubre = hora >= r.getHoraInicio() && hora < r.getHoraInicio() + r.getDuracion();
            if (mismoDia && mismaCancha && activa && cubre) {
                return r;
            }
        }
        return null;
    }
}
