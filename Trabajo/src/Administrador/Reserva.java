/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Administrador;

/**
 *
 * @author mathi
 */
public class Reserva {
    private int nro, horaInicio, duracion, contaPart, contaServ, contaPaq;
    private String fecha, estado;
    private Cancha cancha;
    private Jugador titular;
    private Jugador[] participantes;
    private ServiciosAdicionales[] servicios;
    private int[] cantServ;
    private PaquetePromocional[] paquetes;
    private double adelanto;
    private String[] historial;
    private int contaHist;
    private double cargos;
    private boolean facturada;
    private Empleados registradaPor;
    private Empleados supervisadaPor;
    private boolean adelantoDevuelto;
    private double montoAlquiler, montoServicios, montoPaquetes;

    public Reserva(int horaInicio, int duracion, String fecha, Cancha cancha, Jugador titular) {
        this.horaInicio = horaInicio;
        this.duracion = duracion;
        this.fecha = fecha;
        this.cancha = cancha;
        this.titular = titular;
        this.estado = "Pendiente";
        this.adelanto = 0;
        this.participantes = new Jugador[50];
        this.servicios = new ServiciosAdicionales[10];
        this.cantServ = new int[10];
        this.paquetes = new PaquetePromocional[5];
        this.historial = new String[20];
        this.participantes[0] = titular;
        this.contaPart = 1;
    }
    
    public void AgregarJugador(Jugador j){
        if(contaPart < participantes.length){
            participantes[contaPart] = j;
            contaPart++;
        }
    }
    
    public void AgregarServicio(ServiciosAdicionales s, int cant){
        if(contaServ < servicios.length) {
            servicios[contaServ] = s;
            cantServ[contaServ] = cant;
            contaServ++;
        }
    }
    
    public void AgregarPaquete(PaquetePromocional p) {
        if(contaPaq < paquetes.length) {
            paquetes[contaPaq] = p;
            contaPaq++;
        }
    }
    
    public void RegistrarHistorial(String cambio){
        if(contaHist < historial.length) {
            historial[contaHist] = cambio;
            contaHist++;
        }
    }
    
    public String VerHistorial() {
        String cad = "";
        for(int i = 0; i < contaHist; i++) {
            cad = cad + historial[i] + "\n";
        }
        return cad;
    }
    
    public double CalcularAlquiler() {
        boolean nocturno = horaInicio >= 18;
        return cancha.CalcularTarifa(nocturno) * duracion;
    }

    public int getNro() {
        return nro;
    }

    public void setNro(int nro) {
        this.nro = nro;
    }

    public int getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(int horaInicio) {
        this.horaInicio = horaInicio;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public int getContaPart() {
        return contaPart;
    }

    public void setContaPart(int contaPart) {
        this.contaPart = contaPart;
    }

    public int getContaServ() {
        return contaServ;
    }

    public void setContaServ(int contaServ) {
        this.contaServ = contaServ;
    }

    public int getContaPaq() {
        return contaPaq;
    }

    public void setContaPaq(int contaPaq) {
        this.contaPaq = contaPaq;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Cancha getCancha() {
        return cancha;
    }

    public void setCancha(Cancha cancha) {
        this.cancha = cancha;
    }

    public Jugador getTitular() {
        return titular;
    }

    public void setTitular(Jugador titular) {
        this.titular = titular;
    }

    public Jugador[] getParticipantes() {
        return participantes;
    }

    public void setParticipantes(Jugador[] participantes) {
        this.participantes = participantes;
    }

    public ServiciosAdicionales[] getServicios() {
        return servicios;
    }

    public void setServicios(ServiciosAdicionales[] servicios) {
        this.servicios = servicios;
    }

    public int[] getCantServ() {
        return cantServ;
    }

    public void setCantServ(int[] cantServ) {
        this.cantServ = cantServ;
    }

    public PaquetePromocional[] getPaquetes() {
        return paquetes;
    }

    public void setPaquetes(PaquetePromocional[] paquetes) {
        this.paquetes = paquetes;
    }

    public double getAdelanto() {
        return adelanto;
    }

    public void setAdelanto(double adelanto) {
        this.adelanto = adelanto;
    }

    public String[] getHistorial() {
        return historial;
    }

    public void setHistorial(String[] historial) {
        this.historial = historial;
    }

    public int getContaHist() {
        return contaHist;
    }

    public void setContaHist(int contaHist) {
        this.contaHist = contaHist;
    }
    
    public double getCargos() {
        return cargos;
    }

    public void setCargos(double cargos) {
        this.cargos = cargos;
    }

    public boolean isFacturada() {
        return facturada;
    }

    public void setFacturada(boolean facturada) {
        this.facturada = facturada;
    }
    
    public Empleados getRegistradaPor() {
        return registradaPor;
    }

    public void setRegistradaPor(Empleados registradaPor) {
        this.registradaPor = registradaPor;
    }

    public Empleados getSupervisadaPor() {
        return supervisadaPor;
    }

    public void setSupervisadaPor(Empleados supervisadaPor) {
        this.supervisadaPor = supervisadaPor;
    }

    public boolean esFinalizada() {
        return estado.equals("Finalizada");
    }

    public boolean esCancelada() {
        return estado.equals("Cancelada");
    }

    public boolean isAdelantoDevuelto() {
        return adelantoDevuelto;
    }

    public void setAdelantoDevuelto(boolean adelantoDevuelto) {
        this.adelantoDevuelto = adelantoDevuelto;
    }

    public double getMontoAlquiler() {
        return montoAlquiler;
    }

    public double getMontoServicios() {
        return montoServicios;
    }

    public double getMontoPaquetes() {
        return montoPaquetes;
    }

        public void calcularMontos() {
        double alquiler = CalcularAlquiler();
        double descuento = Redondear(alquiler * titular.CalcularDescuento());
        montoAlquiler = Redondear(alquiler - descuento);

        double s = 0;
        for(int i = 0; i < contaServ; i++) {
            s += servicios[i].getPrecio_unitario() * cantServ[i];
        }
        montoServicios = Redondear(s);

        double p = 0;
        for(int i = 0; i < contaPaq; i++) {
            p += paquetes[i].getPrecio_promocional();
        }
        montoPaquetes = Redondear(p);
    }

    private double Redondear(double valor) {
        return Math.round(valor * 100) / 100.0;
    }
}

