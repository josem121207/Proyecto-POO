package Administrador;

public class ServiciosAdicionales {
    
    private int cod, stock_dispo;
    private double precio_unitario;
    private String nombre;

    public ServiciosAdicionales(int cod, int stock_dispo, double precio_unitario, String nombre) {
        this.cod = cod;
        this.stock_dispo = stock_dispo;
        this.precio_unitario = precio_unitario;
        this.nombre = nombre;
    }

    public int getCod() {
        return cod;
    }

    public void setCod(int cod) {
        this.cod = cod;
    }

    public int getStock_dispo() {
        return stock_dispo;
    }

    public void setStock_dispo(int stock_dispo) {
        this.stock_dispo = stock_dispo;
    }

    public double getPrecio_unitario() {
        return precio_unitario;
    }

    public void setPrecio_unitario(double precio_unitario) {
        this.precio_unitario = precio_unitario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String VerInfo() {
    
        return "Código: " + this.cod +
                "\nNombre: " + this.nombre +
                "\nPrecio unitario: " + this.precio_unitario +
                "\nStock disponible: " + this.stock_dispo;
        
    }
    
}
