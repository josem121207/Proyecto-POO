package Administrador;

public class GestionReservas {
    private Reserva[] arreglo;
    private int contador;
    private int correlativo;
    private GestionCanchas gc;
    private GestionJugador gj;
    private GestionServicios gs;
    private String ultimoMensaje;

    public GestionReservas(GestionCanchas gc, GestionJugador gj, GestionServicios gs) {
        arreglo = new Reserva[500];
        contador = 0;
        correlativo = 1;
        this.gc = gc;
        this.gj = gj;
        this.gs = gs;
        ultimoMensaje = "";
    }

    public void RegistrarReserva(Reserva x, Empleados recepcionista) {
        x.setRegistradaPor(recepcionista);
        RegistrarReserva(x);
    }

    public void RegistrarReserva(Reserva x) {
        if(contador >= arreglo.length) {
            Mensaje("No hay espacio. La reserva no ha sido registrada");
            return;
        }
        boolean valido = true;

        Cancha cancha = gc.BuscarCancha(x.getCancha().getCod());
        if(cancha == null) {
            Mensaje("La cancha no está registrada");
            valido = false;
        }
        if(valido) {
            x.setCancha(cancha);
            Jugador titular = gj.BuscarJugador(x.getTitular().getDni());
            if(titular == null) {
                Mensaje("El titular no está registrado");
                valido = false;
            }
            else {
                x.setTitular(titular);
            }
        }
        for(int i = 0; i < x.getContaPart() && valido; i++) {
            if(gj.BuscarJugador(x.getParticipantes()[i].getDni()) == null) {
                Mensaje("El jugador con DNI " + x.getParticipantes()[i].getDni() + " no está registrado");
                valido = false;
            }
        }

        if(valido && cancha.getEstado().equals("En Mantenimiento")) {
            Mensaje("La cancha " + cancha.getNombre() + " está en mantenimiento y no puede reservarse");
            valido = false;
        }
        if(valido && (x.getDuracion() < 1 || x.getDuracion() > 3)) {
            Mensaje("La duración debe ser de 1 a 3 horas");
            valido = false;
        }
        if(valido && (x.getHoraInicio() < 8 || x.getHoraInicio() + x.getDuracion() > 23)) {
            Mensaje("El horario debe estar dentro de la atención (08:00 a 23:00)");
            valido = false;
        }
        if(valido) {
            Reserva cruce = BuscarCruce(x);
            if(cruce != null) {
                Mensaje("La cancha " + cancha.getNombre() + " ya está reservada de " +
                        Hora(cruce.getHoraInicio()) + " a " + Hora(cruce.getHoraInicio() + cruce.getDuracion()));
                valido = false;
            }
        }
        if(valido && x.getContaPart() > cancha.getCap_max()) {
            Mensaje("Los participantes superan la capacidad de la cancha (" + cancha.getCap_max() + ")");
            valido = false;
        }

        for(int i = 0; i < x.getContaServ() && valido; i++) {
            ServiciosAdicionales reg = gs.BuscarServicio(x.getServicios()[i].getCod());
            if(reg == null) {
                Mensaje("El servicio " + x.getServicios()[i].getNombre() + " no está registrado");
                valido = false;
            }
            else {
                x.getServicios()[i] = reg;
                if(x.getCantServ()[i] > reg.getStock_dispo()) {
                    Mensaje("Stock insuficiente de " + reg.getNombre());
                    valido = false;
                }
            }
        }
        for(int i = 0; i < x.getContaPaq() && valido; i++) {
            PaquetePromocional reg = gs.BuscarPaquete(x.getPaquetes()[i].getNombre());
            if(reg == null) {
                Mensaje("El paquete " + x.getPaquetes()[i].getNombre() + " no está registrado");
                valido = false;
            }
            else {
                x.getPaquetes()[i] = reg;
                for(int j = 0; j < reg.getServicio().length && valido; j++) {
                    ServiciosAdicionales s = gs.BuscarServicio(reg.getServicio()[j].getCod());
                    if(s == null || s.getStock_dispo() < 1) {
                        Mensaje("Stock insuficiente en el paquete " + reg.getNombre());
                        valido = false;
                    }
                }
            }
        }

        if(valido) {
            x.setNro(correlativo);
            correlativo++;
            DescontarStock(x);
            arreglo[contador] = x;
            contador++;
            x.RegistrarHistorial("Registrada en estado Pendiente");
            Mensaje("Reserva N° " + x.getNro() + " registrada en estado Pendiente");
        }
    }

    public void ConfirmarReserva(int nro) {
        int pos = Buscar(nro);
        if(pos == -1) {
            Mensaje("No se encontró la reserva");
            return;
        }
        Reserva r = arreglo[pos];
        if(!r.getEstado().equals("Pendiente")) {
            Mensaje("Solo se puede confirmar una reserva Pendiente");
            return;
        }
        r.setAdelanto(r.CalcularAlquiler() * 0.5);
        r.setEstado("Confirmada");
        r.RegistrarHistorial("Pendiente -> Confirmada (adelanto 50%)");
        Mensaje("Reserva confirmada. Adelanto cobrado: S/ " + r.getAdelanto());
    }

    public void IniciarPartido(int nro) {
        IniciarPartido(nro, null);
    }

    public void IniciarPartido(int nro, Empleados encargado) {
        int pos = Buscar(nro);
        if(pos == -1) {
            Mensaje("No se encontró la reserva");
            return;
        }
        Reserva r = arreglo[pos];
        if(!r.getEstado().equals("Confirmada")) {
            Mensaje("Solo se puede iniciar un partido de una reserva Confirmada");
            return;
        }
        r.setEstado("En Juego");
        r.setSupervisadaPor(encargado);
        r.getCancha().setEstado("Ocupada");
        r.RegistrarHistorial("Confirmada -> En Juego");
        Mensaje("Partido iniciado. La cancha " + r.getCancha().getNombre() + " está Ocupada");
    }

    public void FinalizarPartido(int nro) {
        int pos = Buscar(nro);
        if(pos == -1) {
            Mensaje("No se encontró la reserva");
            return;
        }
        Reserva r = arreglo[pos];
        if(!r.getEstado().equals("En Juego")) {
            Mensaje("Solo se puede finalizar una reserva En Juego");
            return;
        }
        r.setEstado("Finalizada");
        r.calcularMontos();
        r.getCancha().setEstado("Disponible");
        r.RegistrarHistorial("En Juego -> Finalizada");
        Mensaje("Reserva finalizada. La cancha " + r.getCancha().getNombre() + " está Disponible");
        VerificarFrecuente(r.getTitular());
    }

    public void CancelarReserva(int nro, int horasAnticipacion) {
        int pos = Buscar(nro);
        if(pos == -1) {
            Mensaje("No se encontró la reserva");
            return;
        }
        Reserva r = arreglo[pos];
        if(!(r.getEstado().equals("Pendiente") || r.getEstado().equals("Confirmada"))) {
            Mensaje("Solo se pueden cancelar reservas Pendientes o Confirmadas");
            return;
        }
        DevolverStock(r);
        if(horasAnticipacion >= 24) {
            Mensaje("Cancelación con 24 horas o más. Se devuelve el adelanto de S/ " + r.getAdelanto());
            r.setAdelanto(0);
        }
        else {
            Mensaje("Cancelación con menos de 24 horas. El adelanto de S/ " + r.getAdelanto() + " queda retenido");
        }
        r.setEstado("Cancelada");
        r.RegistrarHistorial("Cancelada (anticipación: " + horasAnticipacion + " h)");
    }

    public int getCantidad() {
        return contador;
    }

    public Reserva obtener(int pos) {
        return arreglo[pos];
    }

    private int Buscar(int nro) {
        for(int i = 0; i < contador; i++) {
            if(arreglo[i].getNro() == nro) {
                return i;
            }
        }
        return -1;
    }

    private void DescontarStock(Reserva r) {
        for(int i = 0; i < r.getContaServ(); i++) {
            ServiciosAdicionales s = r.getServicios()[i];
            s.setStock_dispo(s.getStock_dispo() - r.getCantServ()[i]);
        }
        for(int i = 0; i < r.getContaPaq(); i++) {
            PaquetePromocional p = r.getPaquetes()[i];
            for(int j = 0; j < p.getServicio().length; j++) {
                ServiciosAdicionales s = gs.BuscarServicio(p.getServicio()[j].getCod());
                if(s != null) {
                    s.setStock_dispo(s.getStock_dispo() - 1);
                }
            }
        }
    }

    private void DevolverStock(Reserva r) {
        for(int i = 0; i < r.getContaServ(); i++) {
            ServiciosAdicionales s = r.getServicios()[i];
            s.setStock_dispo(s.getStock_dispo() + r.getCantServ()[i]);
        }
        for(int i = 0; i < r.getContaPaq(); i++) {
            PaquetePromocional p = r.getPaquetes()[i];
            for(int j = 0; j < p.getServicio().length; j++) {
                ServiciosAdicionales s = gs.BuscarServicio(p.getServicio()[j].getCod());
                if(s != null) {
                    s.setStock_dispo(s.getStock_dispo() + 1);
                }
            }
        }
    }

    private Reserva BuscarCruce(Reserva x) {
        for(int i = 0; i < contador; i++) {
            Reserva r = arreglo[i];
            boolean activa = !r.getEstado().equals("Cancelada") && !r.getEstado().equals("Finalizada");
            if(activa && r.getCancha().getCod() == x.getCancha().getCod() && r.getFecha().equals(x.getFecha())) {
                if(x.getHoraInicio() < r.getHoraInicio() + r.getDuracion() &&
                   r.getHoraInicio() < x.getHoraInicio() + x.getDuracion()) {
                    return r;
                }
            }
        }
        return null;
    }

    private String Hora(int h) {
        return h + ":00";
    }

    private int ContarFinalizadas(int dni) {
        int total = 0;
        for(int i = 0; i < contador; i++) {
            if(arreglo[i].getTitular().getDni() == dni && arreglo[i].getEstado().equals("Finalizada")) {
                total++;
            }
        }
        return total;
    }

    private void VerificarFrecuente(Jugador t) {
        if(!(t instanceof JugadorRegular)) {
            return;
        }
        if(ContarFinalizadas(t.getDni()) < 5) {
            return;
        }

        Jugador nuevo = new JugadorFrecuente(t.getDni(), t.getTelefono(), t.getNombres(), t.getApellidos(), t.getCorreo());
        gj.ReemplazarJugador(nuevo);

        for(int i = 0; i < contador; i++) {
            Reserva r = arreglo[i];
            boolean abierta = !r.getEstado().equals("Finalizada") && !r.getEstado().equals("Cancelada");
            if(abierta && r.getTitular().getDni() == t.getDni()) {
                r.setTitular(nuevo);
            }
        }
        Mensaje(t.getNombres() + " " + t.getApellidos() + " ahora es jugador Frecuente");
    }

    public void AgregarCargo(int nro, double monto, String descripcion) {
        int pos = Buscar(nro);
        if(pos == -1) {
            Mensaje("No se encontró la reserva");
            return;
        }
        Reserva r = arreglo[pos];
        if(!r.getEstado().equals("En Juego")) {
            Mensaje("Solo se pueden registrar incidencias en una reserva En Juego");
            return;
        }
        if(monto <= 0) {
            Mensaje("El monto de la incidencia debe ser mayor que cero");
            return;
        }
        r.setCargos(r.getCargos() + monto);
        r.RegistrarHistorial("Incidencia: " + descripcion + " S/ " + monto);
        Mensaje("Incidencia registrada");
    }

    public Comprobante Facturar(int nro, String tipo, String ruc, String razonSocial) {
        int pos = Buscar(nro);
        if(pos == -1) {
            Mensaje("No se encontró la reserva");
            return null;
        }
        Reserva r = arreglo[pos];
        if(!r.getEstado().equals("Finalizada")) {
            Mensaje("Solo se puede facturar una reserva Finalizada");
            return null;
        }
        if(r.isFacturada()) {
            Mensaje("Esta reserva ya fue facturada");
            return null;
        }
        if(!tipo.equals("Boleta") && !tipo.equals("Factura")) {
            Mensaje("El tipo de comprobante debe ser Boleta o Factura");
            return null;
        }
        if(tipo.equals("Factura") && (ruc == null || ruc.length() != 11 || razonSocial == null || razonSocial.isEmpty())) {
            Mensaje("Para emitir Factura se requiere RUC de 11 dígitos y razón social");
            return null;
        }

        Jugador titular = gj.BuscarJugador(r.getTitular().getDni());
        if(titular == null) {
            titular = r.getTitular();
        }

        Comprobante c = new Comprobante(r, titular, tipo, ruc, razonSocial);
        r.setFacturada(true);
        r.RegistrarHistorial("Facturada: " + tipo + " N° " + c.getNro());
        Mensaje(c.VerInfo());
        return c;
    }

    public String getUltimoMensaje() {
        return ultimoMensaje;
    }

    private void Mensaje(String texto) {
        ultimoMensaje = texto;
        System.out.println(texto);
    }
}