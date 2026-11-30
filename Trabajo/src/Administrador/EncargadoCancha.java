package Administrador;

public class EncargadoCancha extends Empleados {

    public EncargadoCancha(int dni, String nombres, String apellidos, String usuario, String contra, String rol) {
        super(dni, nombres, apellidos, usuario, contra, rol);
    }

    @Override
    public boolean tienePermiso(String opcion) {
        return opcion.equals(PARTIDOS) || opcion.equals(AGENDA);
    }
}