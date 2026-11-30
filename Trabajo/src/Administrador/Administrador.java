package Administrador;

public class Administrador extends Empleados {

    public Administrador(int dni, String nombres, String apellidos, String usuario, String contra, String rol) {
        super(dni, nombres, apellidos, usuario, contra, rol);
    }
    @Override
    public boolean tienePermiso(String opcion) {
        return opcion.equals(PERSONAL) || opcion.equals(CANCHAS)
                || opcion.equals(SERVICIOS) || opcion.equals(REPORTES)
                || opcion.equals(AGENDA);
    }
}

