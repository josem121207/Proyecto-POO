package Administrador;

public class PaquetePromocional {
    
    private String nombre;
    private ServiciosAdicionales [] servicio;
    private int precio_promocional;

    public PaquetePromocional(String nombre, ServiciosAdicionales[] servicio, int precio_promocional) {
        this.nombre = nombre;
        this.servicio = servicio;
        this.precio_promocional = precio_promocional;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ServiciosAdicionales[] getServicio() {
        return servicio;
    }

    public void setServicio(ServiciosAdicionales[] servicio) {
        this.servicio = servicio;
    }

    public int getPrecio_promocional() {
        return precio_promocional;
    }

    public void setPrecio_promocional(int precio_promocional) {
        this.precio_promocional = precio_promocional;
    }
    
    public String VerInfo() {
    
        return "\nNombre: " + this.nombre +
                "\nPrecio promocional: " + this.precio_promocional;
        
    }
    
}
