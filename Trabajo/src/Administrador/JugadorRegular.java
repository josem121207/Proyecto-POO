package Administrador;

public class JugadorRegular extends Jugador {

    public JugadorRegular(int dni, int telefono, String nombres, String apellidos, String correo) {
        super(dni, telefono, nombres, apellidos, correo);
    }

    @Override
    public double CalcularDescuento() {
        
        return 0;
        
    }
    
}
