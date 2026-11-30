package Administrador;

public class Futbol5 extends Cancha {

    public Futbol5(int cod, int cap_max, double tarifa_base, String nombre, String tipo, String estado) {
        super(cod, cap_max, tarifa_base, nombre, tipo, estado);
    }

    @Override
    public double CalcularTarifa(boolean nocturno) {
        
        if(nocturno) {
            return this.tarifa_base * 1.10;
        }
        else {
            return this.tarifa_base;
        }
        
    }
    
}
