package Administrador;

public class GestionCanchas {

    private Cancha[] arreglo;
    private int contador;
    private String ultimoMensaje;

    public GestionCanchas() {
        arreglo = new Cancha[100];
        contador = 0;
        ultimoMensaje = "";
    }

    public void RegistrarCanchas(Cancha x) {
        if(contador < arreglo.length) {
            boolean repetido = false;
            for(int i = 0; i < contador; i++) {
                if(arreglo[i].getCod() == x.getCod()) {
                    Mensaje("Código repetido. No se puede registrar la cancha");
                    repetido = true;
                    break;
                }
            }
            if(repetido == false) {
                arreglo[contador] = x;
                contador++;
                Mensaje("Cancha registrada de forma correcta");
            }
        }
        else {
            Mensaje("No hay espacio. La cancha no ha sido registrada");
        }
    }

    public void ModificarCanchas(Cancha x) {
        boolean encontrar = false;
        for(int i = 0; i < contador; i++) {
            if(arreglo[i].getCod() == x.getCod()) {
                encontrar = true;
                arreglo[i].setNombre(x.getNombre());
                arreglo[i].setTipo(x.getTipo());
                arreglo[i].setEstado(x.getEstado());
                arreglo[i].setCap_max(x.getCap_max());
                arreglo[i].setTarifa_base(x.getTarifa_base());
                break;
            }
        }
        if(encontrar) {
            Mensaje("Se modificó la cancha de forma correcta");
        }
        else {
            Mensaje("No se encontró la cancha a modificar");
        }
    }

    public void EliminarCanchas(int cod) {
        boolean encontrar = false;
        for(int i = 0; i < contador; i++) {
            if(arreglo[i].getCod() == cod) {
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
            Mensaje("Se eliminó la cancha de forma correcta");
        }
        else {
            Mensaje("No se encontró la cancha a eliminar");
        }
    }

    public Cancha BuscarCancha(int cod) {
        for(int i = 0; i < contador; i++) {
            if(arreglo[i].getCod() == cod) {
                return arreglo[i];
            }
        }
        return null;
    }

    public int getCantidad() {
        return contador;
    }

    public Cancha obtener(int pos) {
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
