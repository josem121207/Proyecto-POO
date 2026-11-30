package Administrador;

public class GestionServicios {
    
    private ServiciosAdicionales[] arreglo1;
    private PaquetePromocional[] arreglo2;
    private int contador1;
    private int contador2;
    private String ultimoMensaje;

    public GestionServicios() {
        arreglo1 = new ServiciosAdicionales[100];
        arreglo2 = new PaquetePromocional[100];
        contador1 = 0;
        contador2 = 0;
        ultimoMensaje = "";
    }

    public void IngresarServiciosAdicionales(ServiciosAdicionales x) {
        if(contador1 >= arreglo1.length) {
            Mensaje("No hay espacio. El servicio no ha sido ingresado");
            return;
        }
        if(!DatosServicioValidos(x)) {
            Mensaje("Campo obligatorio o valor no válido. Revise nombre, precio y stock");
            return;
        }
        if(BuscarServicio(x.getCod()) != null) {
            Mensaje("Código repetido. El servicio no ha sido ingresado");
            return;
        }
        arreglo1[contador1] = x;
        contador1++;
        Mensaje("Servicio ingresado de forma correcta");
    }

    public void ModificarServiciosAdicionales(int cod, ServiciosAdicionales x) {
        ServiciosAdicionales actual = BuscarServicio(cod);
        if(actual == null) {
            Mensaje("No se encontró el servicio adicional a modificar");
            return;
        }
        if(!DatosServicioValidos(x)) {
            Mensaje("Campo obligatorio o valor no válido. No se modificó el servicio");
            return;
        }
        if(x.getCod() != cod && BuscarServicio(x.getCod()) != null) {
            Mensaje("Código repetido. No se modificó el servicio");
            return;
        }
        actual.setCod(x.getCod());
        actual.setNombre(x.getNombre());
        actual.setStock_dispo(x.getStock_dispo());
        actual.setPrecio_unitario(x.getPrecio_unitario());
        Mensaje("Se modificó el servicio adicional de forma correcta");
    }

    public void EliminarServiciosAdicionales(int cod) {
        boolean encontrar = false;
        for(int i = 0; i < contador1; i++) {
            if(arreglo1[i].getCod() == cod) {
                encontrar = true;
                for(int j = i; j < contador1 - 1; j++) {
                    arreglo1[j] = arreglo1[j+1];
                }
                arreglo1[contador1-1] = null;
                contador1--;
                break;
            }
        }
        if(encontrar) {
            Mensaje("Se eliminó el servicio adicional de forma correcta");
        }
        else {
            Mensaje("No se encontró el servicio adicional a eliminar");
        }
    }

    public void IngresarPaquetePromocional(PaquetePromocional x) {
        if(contador2 >= arreglo2.length) {
            Mensaje("No hay espacio. El paquete no ha sido ingresado");
            return;
        }
        if(x.getNombre() == null || x.getNombre().isEmpty() || x.getPrecio_promocional() <= 0) {
            Mensaje("Campo obligatorio o precio no válido. Revise nombre y precio");
            return;
        }
        if(BuscarPaquete(x.getNombre()) != null) {
            Mensaje("Nombre repetido. El paquete no ha sido ingresado");
            return;
        }
        if(!ServiciosDelPaqueteValidos(x.getServicio())) {
            Mensaje("El paquete debe incluir al menos un servicio, y todos deben estar registrados");
            return;
        }
        arreglo2[contador2] = x;
        contador2++;
        Mensaje("Paquete promocional ingresado de forma correcta");
    }

    public void ModificarPaquetePromocional(String nombre, PaquetePromocional x) {
        PaquetePromocional actual = BuscarPaquete(nombre);
        if(actual == null) {
            Mensaje("No se encontró el paquete promocional a modificar");
            return;
        }
        if(x.getNombre() == null || x.getNombre().isEmpty() || x.getPrecio_promocional() <= 0) {
            Mensaje("Campo obligatorio o precio no válido. No se modificó el paquete");
            return;
        }
        if(!x.getNombre().equals(nombre) && BuscarPaquete(x.getNombre()) != null) {
            Mensaje("Nombre repetido. No se modificó el paquete");
            return;
        }
        if(!ServiciosDelPaqueteValidos(x.getServicio())) {
            Mensaje("El paquete debe incluir al menos un servicio, y todos deben estar registrados");
            return;
        }
        actual.setNombre(x.getNombre());
        actual.setServicio(x.getServicio());
        actual.setPrecio_promocional(x.getPrecio_promocional());
        Mensaje("Se modificó el paquete promocional de forma correcta");
    }

    public void EliminarPaquetePromocional(String nombre) {
        boolean encontrar = false;
        for(int i = 0; i < contador2; i++) {
            if(arreglo2[i].getNombre().equals(nombre)) {
                encontrar = true;
                for(int j = i; j < contador2 - 1; j++) {
                    arreglo2[j] = arreglo2[j+1];
                }
                arreglo2[contador2-1] = null;
                contador2--;
                break;
            }
        }
        if(encontrar) {
            Mensaje("Se eliminó el paquete promocional de forma correcta");
        }
        else {
            Mensaje("No se encontró el paquete promocional a eliminar");
        }
    }

    public ServiciosAdicionales BuscarServicio(int cod) {
        for(int i = 0; i < contador1; i++) {
            if(arreglo1[i].getCod() == cod) {
                return arreglo1[i];
            }
        }
        return null;
    }

    public PaquetePromocional BuscarPaquete(String nombre) {
        for(int i = 0; i < contador2; i++) {
            if(arreglo2[i].getNombre().equals(nombre)) {
                return arreglo2[i];
            }
        }
        return null;
    }

    public int getCantidadServicios() {
        return contador1;
    }

    public ServiciosAdicionales obtenerServicio(int pos) {
        return arreglo1[pos];
    }

    public int getCantidadPaquetes() {
        return contador2;
    }

    public PaquetePromocional obtenerPaquete(int pos) {
        return arreglo2[pos];
    }

    public String getUltimoMensaje() {
        return ultimoMensaje;
    }

    private boolean DatosServicioValidos(ServiciosAdicionales x) {
        return x.getNombre() != null && !x.getNombre().isEmpty()
                && x.getPrecio_unitario() > 0 && x.getStock_dispo() >= 0;
    }

    private boolean ServiciosDelPaqueteValidos(ServiciosAdicionales[] lista) {
        if(lista == null || lista.length == 0) {
            return false;
        }
        for(int i = 0; i < lista.length; i++) {
            if(lista[i] == null || BuscarServicio(lista[i].getCod()) == null) {
                return false;
            }
        }
        return true;
    }

    private void Mensaje(String texto) {
        ultimoMensaje = texto;
        System.out.println(texto);
    }
}