package Administrador;

public class Recepcionista extends Empleados {

    public Recepcionista(int dni, String nombres, String apellidos, String usuario, String contra, String rol) {
        super(dni, nombres, apellidos, usuario, contra, rol);
    }

    @Override
    public boolean tienePermiso(String opcion) {
        return opcion.equals(JUGADORES) || opcion.equals(RESERVAS)
                || opcion.equals(AGENDA);
    }
}