package Administrador;

public class GestionJugador {

    private Jugador[] arreglo;
    private int contador;
    private String ultimoMensaje;

    public GestionJugador() {
        arreglo = new Jugador[200];
        contador = 0;
        ultimoMensaje = "";
    }

    public void IngresarJugador(Jugador x) {
        if(contador < arreglo.length) {
            boolean repetido = false;
            boolean vacio = false;
            if(x.getDni() == 0 || x.getTelefono() == 0 || x.getNombres() == null || x.getNombres().isEmpty() || x.getApellidos() == null || x.getApellidos().isEmpty() || x.getCorreo() == null || x.getCorreo().isEmpty()) {
                Mensaje("Campo obligatorio. Por favor ingresar datos.");
                vacio = true;
            }
            for(int i = 0; i < contador; i++) {
                if(arreglo[i].getDni() == x.getDni()) {
                    Mensaje("DNI repetido. No se pudo ingresar al jugador.");
                    repetido = true;
                    break;
                }
            }
            if(repetido == false && vacio == false) {
                arreglo[contador] = x;
                contador++;
                Mensaje("Jugador ingresado de forma correcta");
            }
        }
        else {
            Mensaje("No hay espacio");
        }
    }

    public void ModificarJugador(int dni, Jugador x) {
        boolean encontrar = false;
        boolean vacio = false;
        boolean repetido = false;
        if(x.getDni() == 0 || x.getTelefono() == 0 || x.getNombres() == null || x.getNombres().isEmpty() || x.getApellidos() == null || x.getApellidos().isEmpty() || x.getCorreo() == null || x.getCorreo().isEmpty()) {
            Mensaje("Campo obligatorio. Por favor ingresar datos.");
            vacio = true;
        }
        for(int i = 0; i < contador; i++) {
            if(arreglo[i].getDni() == x.getDni() && arreglo[i].getDni() != dni) {
                repetido = true;
                Mensaje("DNI repetido. No se pudo modificar al jugador.");
                break;
            }
        }
        if(vacio == false && repetido == false) {
            for(int i = 0; i < contador; i++) {
                if(arreglo[i].getDni() == dni) {
                    encontrar = true;
                    arreglo[i].setDni(x.getDni());
                    arreglo[i].setNombres(x.getNombres());
                    arreglo[i].setApellidos(x.getApellidos());
                    arreglo[i].setCorreo(x.getCorreo());
                    arreglo[i].setTelefono(x.getTelefono());
                    break;
                }
            }
        }
        if(encontrar) {
            Mensaje("Se modificó al jugador de forma correcta");
        }
        else if(vacio == false && repetido == false) {
            Mensaje("No se encontró el jugador a modificar");
        }
    }

    public void EliminarJugador(int dni) {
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
            Mensaje("Se eliminó al jugador de forma correcta");
        }
        else {
            Mensaje("No se encontró el jugador a eliminar");
        }
    }

    public Jugador BuscarJugador(int dni) {
        for(int i = 0; i < contador; i++) {
            if(arreglo[i].getDni() == dni) {
                return arreglo[i];
            }
        }
        return null;
    }

    public void ReemplazarJugador(Jugador x) {
        for(int i = 0; i < contador; i++) {
            if(arreglo[i].getDni() == x.getDni()) {
                arreglo[i] = x;
                break;
            }
        }
    }

    public int getCantidad() {
        return contador;
    }

    public Jugador obtener(int pos) {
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