package Administrador;

/**
 * RF08 - Reportes gerenciales.
 * Recorre los arreglos de objetos (hasta getCantidad()). Cada reporte devuelve
 * una matriz String[filas][columnas] que la ventana muestra en un JTable.
 * La ultima fila es siempre TOTAL.
 */
public class Reportes {

    public static final int HORAS_ATENCION_DIA = 15; 

    private GestionCanchas canchas;
    private GestionReservas reservas;
    private GestionEmpleados empleados;
    private GestionJugador jugadores;

    public Reportes(GestionCanchas canchas, GestionReservas reservas,
            GestionEmpleados empleados, GestionJugador jugadores) {
        this.canchas = canchas;
        this.reservas = reservas;
        this.empleados = empleados;
        this.jugadores = jugadores;
    }

    private String dosDecimales(double monto) {
        return String.format("%.2f", monto);
    }


    public String[] columnasOcupacion() {
        String[] col = {"Codigo", "Cancha", "Tipo", "Horas reservadas", "Horas disponibles", "% Ocupacion"};
        return col;
    }

    public int horasReservadas(Cancha c, Fecha desde, Fecha hasta) {
        int horas = 0;
        for (int i = 0; i < reservas.getCantidad(); i++) {
            Reserva r = reservas.obtener(i);
            Fecha f = Fecha.desdeTexto(r.getFecha());
            if (r.getCancha().getCod() == c.getCod() && !r.esCancelada()
                    && f != null && f.estaEntre(desde, hasta)) {
                horas += r.getDuracion();
            }
        }
        return horas;
    }

    public String[][] ocupacionPorCancha(Fecha desde, Fecha hasta) {
        int n = canchas.getCantidad();
        String[][] datos = new String[n + 1][6];
        int horasDisponibles = Fecha.diasEntre(desde, hasta) * HORAS_ATENCION_DIA;
        int totalHoras = 0;

        for (int i = 0; i < n; i++) {
            Cancha c = canchas.obtener(i);
            int horas = horasReservadas(c, desde, hasta);
            double porcentaje = horasDisponibles > 0 ? horas * 100.0 / horasDisponibles : 0;
            totalHoras += horas;

            datos[i][0] = String.valueOf(c.getCod());
            datos[i][1] = c.getNombre();
            datos[i][2] = c.getTipo();
            datos[i][3] = "" + horas;
            datos[i][4] = "" + horasDisponibles;
            datos[i][5] = dosDecimales(porcentaje) + " %";
        }

        int totalDisponibles = horasDisponibles * n;
        double porcentajeTotal = totalDisponibles > 0 ? totalHoras * 100.0 / totalDisponibles : 0;
        datos[n][0] = "TOTAL";
        datos[n][1] = n + " canchas";
        datos[n][2] = "";
        datos[n][3] = "" + totalHoras;
        datos[n][4] = "" + totalDisponibles;
        datos[n][5] = dosDecimales(porcentajeTotal) + " %";
        return datos;
    }


    public String[] columnasProductividad() {
        String[] col = {"DNI", "Empleado", "Rol", "Reservas registradas", "Partidos supervisados"};
        return col;
    }

    public int reservasRegistradasPor(Empleados e) {
        int c = 0;
        for (int i = 0; i < reservas.getCantidad(); i++) {
            Reserva r = reservas.obtener(i);
            if (r.getRegistradaPor() != null && r.getRegistradaPor().getDni() == e.getDni()) {
                c++;
            }
        }
        return c;
    }

    public int partidosSupervisadosPor(Empleados e) {
        int c = 0;
        for (int i = 0; i < reservas.getCantidad(); i++) {
            Reserva r = reservas.obtener(i);
            if (r.getSupervisadaPor() != null && r.getSupervisadaPor().getDni() == e.getDni()
                    && (r.getEstado().equals("En Juego") || r.esFinalizada())) {
                c++;
            }
        }
        return c;
    }

    public String[][] productividadPersonal() {
        int n = 0;
        for (int i = 0; i < empleados.getCantidad(); i++) {
            Empleados e = empleados.obtener(i);
            if (e instanceof Recepcionista || e instanceof EncargadoCancha) {
                n++;
            }
        }

        String[][] datos = new String[n + 1][5];
        int fila = 0, totalRegistradas = 0, totalSupervisados = 0;

        for (int i = 0; i < empleados.getCantidad(); i++) {
            Empleados e = empleados.obtener(i);
            if (e instanceof Recepcionista) {
                int reg = reservasRegistradasPor(e);
                totalRegistradas += reg;
                datos[fila][0] = String.valueOf(e.getDni());
                datos[fila][1] = e.getNombres() + " " + e.getApellidos();
                datos[fila][2] = e.getRol();
                datos[fila][3] = "" + reg;
                datos[fila][4] = "-";
                fila++;
            }
        }
        for (int i = 0; i < empleados.getCantidad(); i++) {
            Empleados e = empleados.obtener(i);
            if (e instanceof EncargadoCancha) {
                int sup = partidosSupervisadosPor(e);
                totalSupervisados += sup;
                datos[fila][0] = String.valueOf(e.getDni());
                datos[fila][1] = e.getNombres() + " " + e.getApellidos();
                datos[fila][2] = e.getRol();
                datos[fila][3] = "-";
                datos[fila][4] = "" + sup;
                fila++;
            }
        }

        datos[n][0] = "TOTAL";
        datos[n][1] = n + " empleados";
        datos[n][2] = "";
        datos[n][3] = "" + totalRegistradas;
        datos[n][4] = "" + totalSupervisados;
        return datos;
    }


    public String[] columnasJugadoresTop() {
        String[] col = {"Puesto", "DNI", "Jugador", "Telefono", "Reservas finalizadas"};
        return col;
    }

    public int reservasFinalizadasDe(Jugador j) {
        int c = 0;
        for (int i = 0; i < reservas.getCantidad(); i++) {
            Reserva r = reservas.obtener(i);
            if (r.esFinalizada() && r.getTitular().getDni() == j.getDni()) {
                c++;
            }
        }
        return c;
    }

    public String[][] jugadoresTop() {
        Jugador[] lista = new Jugador[jugadores.getCantidad()];
        int[] conteo = new int[jugadores.getCantidad()];
        int n = 0;
        for (int i = 0; i < jugadores.getCantidad(); i++) {
            Jugador j = jugadores.obtener(i);
            int c = reservasFinalizadasDe(j);
            if (c > 0) {
                lista[n] = j;
                conteo[n] = c;
                n++;
            }
        }

        for (int i = 0; i < n - 1; i++) {
            for (int k = 0; k < n - 1 - i; k++) {
                if (conteo[k] < conteo[k + 1]) {
                    int auxC = conteo[k];
                    conteo[k] = conteo[k + 1];
                    conteo[k + 1] = auxC;

                    Jugador auxJ = lista[k];
                    lista[k] = lista[k + 1];
                    lista[k + 1] = auxJ;
                }
            }
        }

        // 3) paso a la matriz
        String[][] datos = new String[n + 1][5];
        int total = 0;
        for (int i = 0; i < n; i++) {
            total += conteo[i];
            datos[i][0] = "" + (i + 1);
            datos[i][1] = String.valueOf(lista[i].getDni());
            datos[i][2] = lista[i].getNombres() + " " + lista[i].getApellidos();
            datos[i][3] = String.valueOf(lista[i].getTelefono());
            datos[i][4] = "" + conteo[i];
        }
        datos[n][0] = "TOTAL";
        datos[n][1] = "";
        datos[n][2] = n + " jugadores";
        datos[n][3] = "";
        datos[n][4] = "" + total;
        return datos;
    }



    public String[] columnasIngresos() {
        String[] col = {"Concepto", "Reservas", "Monto (S/, sin IGV)", "% del total"};
        return col;
    }

    public String[][] ingresos(Fecha desde, Fecha hasta) {
        double alquiler = 0, servicios = 0, paquetes = 0;
        int nAlquiler = 0, nServicios = 0, nPaquetes = 0;

        for (int i = 0; i < reservas.getCantidad(); i++) {
            Reserva r = reservas.obtener(i);
            Fecha f = Fecha.desdeTexto(r.getFecha());
            if (r.esFinalizada() && f != null && f.estaEntre(desde, hasta)) {
                alquiler += r.getMontoAlquiler();
                servicios += r.getMontoServicios();
                paquetes += r.getMontoPaquetes();
                nAlquiler++;
                if (r.getMontoServicios() > 0) {
                    nServicios++;
                }
                if (r.getMontoPaquetes() > 0) {
                    nPaquetes++;
                }
            }
        }

        double total = alquiler + servicios + paquetes;
        String[] conceptos = {"Alquiler de canchas", "Servicios adicionales", "Paquetes promocionales"};
        double[] montos = {alquiler, servicios, paquetes};
        int[] cantidades = {nAlquiler, nServicios, nPaquetes};

        String[][] datos = new String[4][4];
        for (int i = 0; i < 3; i++) {
            double porcentaje = total > 0 ? montos[i] * 100 / total : 0;
            datos[i][0] = conceptos[i];
            datos[i][1] = "" + cantidades[i];
            datos[i][2] = dosDecimales(montos[i]);
            datos[i][3] = dosDecimales(porcentaje) + " %";
        }
        datos[3][0] = "TOTAL";
        datos[3][1] = "" + nAlquiler;
        datos[3][2] = dosDecimales(total);
        datos[3][3] = (total > 0 ? "100.00" : "0.00") + " %";
        return datos;
    }

    public String comoTexto(String[] columnas, String[][] datos) {
        String cad = "";
        for (int j = 0; j < columnas.length; j++) {
            cad += columnas[j] + " | ";
        }
        cad += "\n";
        for (int i = 0; i < datos.length; i++) {
            for (int j = 0; j < datos[i].length; j++) {
                cad += datos[i][j] + " | ";
            }
            cad += "\n";
        }
        return cad;
    }
}