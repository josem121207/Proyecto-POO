/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Administrador;

/**
 *
 * @author mathi
 */

public class Comprobante {
    private final double IGV;
    private static int correlativo;
    private int nro;
    private String tipo, ruc, razonSocial, titular;
    private double alquiler, descuento, servicios, paquetes, cargos, subtotal, igv, total, adelanto, saldo;

    public Comprobante(Reserva r, Jugador t, String tipo, String ruc, String razonSocial) {
        this.IGV = 0.18;
        correlativo++;
        this.nro = correlativo;
        this.tipo = tipo;
        this.ruc = ruc;
        this.razonSocial = razonSocial;
        this.titular = t.getNombres() + " " + t.getApellidos();

        this.alquiler = Redondear(r.CalcularAlquiler());
        this.descuento = Redondear(alquiler * t.CalcularDescuento());

        double s = 0;
        for(int i = 0; i < r.getContaServ(); i++) {
            s += r.getServicios()[i].getPrecio_unitario() * r.getCantServ()[i];
        }
        this.servicios = Redondear(s);

        double p = 0;
        for(int i = 0; i < r.getContaPaq(); i++) {
            p += r.getPaquetes()[i].getPrecio_promocional();
        }
        this.paquetes = Redondear(p);

        this.cargos = Redondear(r.getCargos());
        this.subtotal = Redondear(alquiler - descuento + servicios + paquetes + cargos);
        this.igv = Redondear(subtotal * IGV);
        this.total = Redondear(subtotal + igv);
        this.adelanto = Redondear(r.getAdelanto());
        this.saldo = Redondear(total - adelanto);
    }

    public int getNro() {
        return nro;
    }

    public String VerInfo() {
        String cad = "===== " + tipo.toUpperCase() + " N° " + nro + " =====\n" +
                "Titular: " + titular + "\n";
        if(tipo.equals("Factura")) {
            cad = cad + "RUC: " + ruc + "\nRazón social: " + razonSocial + "\n";
        }
        cad = cad + "Alquiler de cancha: S/ " + alquiler +
                "\nDescuento jugador frecuente: -S/ " + descuento +
                "\nServicios adicionales: S/ " + servicios +
                "\nPaquetes promocionales: S/ " + paquetes +
                "\nCargos por incidencias: S/ " + cargos +
                "\nSubtotal: S/ " + subtotal +
                "\nIGV (18%): S/ " + igv +
                "\nTotal: S/ " + total +
                "\nAdelanto descontado: -S/ " + adelanto +
                "\nSaldo a pagar: S/ " + saldo;
        return cad;
    }

    private double Redondear(double valor) {
        return Math.round(valor * 100) / 100.0;
    }
}