package Administrador;

public class GestionEmpleados {
    private Empleados[] arreglo;
    private int contador;
    private String ultimoMensaje;

    public GestionEmpleados() {
        arreglo = new Empleados[100];
        contador = 0;
        ultimoMensaje = "";
    }

    public void IngresarEmpleados(Empleados x) {
        boolean vacio = false;
        boolean repetido = false;
        if(contador < arreglo.length) {
            if(x.getDni() == 0 || x.getNombres() == null || x.getNombres().isEmpty() || x.getApellidos() == null || x.getApellidos().isEmpty() || x.getUsuario() == null || x.getUsuario().isEmpty() || x.getContra() == null || x.getContra().isEmpty() || x.getRol() == null || x.getRol().isEmpty()) {
                Mensaje("Campo obligatorio. Por favor ingresar datos");
                vacio = true;
            }
            if(vacio == false) {
                for(int i = 0; i < contador; i++) {
                    if(arreglo[i].getDni() == x.getDni()) {
                        Mensaje("DNI repetido. Empleado no ingresado");
                        repetido = true;
                        break;
                    }
                    if(arreglo[i].getUsuario().equalsIgnoreCase(x.getUsuario())) {
                        Mensaje("Usuario repetido. Empleado no ingresado");
                        repetido = true;
                        break;
                    }
                }
            }
            if(vacio == false && repetido == false) {
                arreglo[contador] = x;
                contador++;
                Mensaje("Empleado ingresado de forma correcta");
            }
            else {
                Mensaje("El empleado no ha sido ingresado. Revise el mensaje anterior");
            }
        }
        else {
            Mensaje("No hay espacio. El empleado no ha sido ingresado");
        }
    }

    public void ModificarEmpleados(int dni, Empleados x) {
        boolean encontrar = false;
        boolean vacio = false;
        boolean repetido = false;
        for(int i = 0; i < contador; i++) {
            if(arreglo[i].getDni() == dni) {
                encontrar = true;
                break;
            }
        }
        if(encontrar) {
            if(x.getDni() == 0 || x.getNombres() == null || x.getNombres().isEmpty() || x.getApellidos() == null || x.getApellidos().isEmpty() || x.getUsuario() == null || x.getUsuario().isEmpty() || x.getContra() == null || x.getContra().isEmpty() || x.getRol() == null || x.getRol().isEmpty()) {
                Mensaje("Campo obligatorio. Por favor ingresar datos");
                vacio = true;
            }
            if(vacio == false) {
                for(int i = 0; i < contador; i++) {
                    if(arreglo[i].getDni() == x.getDni() && arreglo[i].getDni() != dni) {
                        Mensaje("DNI repetido. Modificación no realizada");
                        repetido = true;
                        break;
                    }
                    if(arreglo[i].getUsuario().equalsIgnoreCase(x.getUsuario()) && arreglo[i].getDni() != dni) {
                        Mensaje("Usuario repetido. Modificación no realizada");
                        repetido = true;
                        break;
                    }
                }
            }
            if(vacio == false && repetido == false) {
                for(int i = 0; i < contador; i++) {
                    if(arreglo[i].getDni() == dni) {
                        arreglo[i].setDni(x.getDni());
                        arreglo[i].setNombres(x.getNombres());
                        arreglo[i].setApellidos(x.getApellidos());
                        arreglo[i].setUsuario(x.getUsuario());
                        arreglo[i].setContra(x.getContra());
                        arreglo[i].setRol(x.getRol());
                        break;
                    }
                }
                Mensaje("Empleado modificado de forma correcta");
            }
        }
        else {
            Mensaje("No se encontró el empleado a modificar");
        }
    }

    public void EliminarEmpleados(int dni) {
        boolean encontrar = false;
        for(int i = 0; i < contador; i++) {
            if(arreglo[i].getDni() == dni) {
                encontrar = true;
                for(int j = i; j < contador - 1; j++) {
                    arreglo[j] = arreglo[j+1];
                }
                arreglo[contador-1] = null;
                contador--;
                break;
            }
        }
        if(encontrar) {
            Mensaje("Se eliminó al empleado de forma correcta");
        }
        else {
            Mensaje("No se encontró el empleado a eliminar");
        }
    }

    public Empleados BuscarEmpleado(int dni) {
        for(int i = 0; i < contador; i++) {
            if(arreglo[i].getDni() == dni) {
                return arreglo[i];
            }
        }
        return null;
    }

    public int getCantidad() {
        return contador;
    }

    public Empleados obtener(int pos) {
        return arreglo[pos];
    }

    public String getUltimoMensaje() {
        return ultimoMensaje;
    }

    private void Mensaje(String texto) {
        ultimoMensaje = texto;
        System.out.println(texto);
    }
}