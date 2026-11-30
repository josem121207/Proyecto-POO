package Administrador;

public abstract class Cancha {
    
    protected int cod, cap_max;
    protected double tarifa_base;
    protected String nombre, tipo, estado;

    public Cancha(int cod, int cap_max, double tarifa_base, String nombre, String tipo, String estado) {
        this.cod = cod;
        this.cap_max = cap_max;
        this.tarifa_base = tarifa_base;
        this.nombre = nombre;
        this.tipo = tipo;
        this.estado = estado;
    }

    public int getCod() {
        return cod;
    }

    public void setCod(int cod) {
        this.cod = cod;
    }

    public int getCap_max() {
        return cap_max;
    }

    public void setCap_max(int cap_max) {
        this.cap_max = cap_max;
    }

    public double getTarifa_base() {
        return tarifa_base;
    }

    public void setTarifa_base(double tarifa_base) {
        this.tarifa_base = tarifa_base;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public abstract double CalcularTarifa(boolean nocturno);
    
    public String VerInfo() {
    
        return "Código: " + this.cod +
                "\nNombre: " + this.nombre +
                "\nTipo de cancha: " + this.tipo +
                "\nCapacidad máxima de jugadores: " + this.cap_max +
                "\nTarifa base por hora: " + this.tarifa_base +
                "\nEstado: " + this.estado;
        
    }
    
}
