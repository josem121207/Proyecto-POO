package Administrador;

public class JugadorFrecuente extends Jugador {

    public JugadorFrecuente(int dni, int telefono, String nombres, String apellidos, String correo) {
        super(dni, telefono, nombres, apellidos, correo);
    }

    @Override
    public double CalcularDescuento() {
        
        return 0.10;
        
    }

}
