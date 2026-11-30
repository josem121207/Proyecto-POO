package Administrador;

public abstract class Jugador {
    
    protected int dni, telefono;
    protected String nombres, apellidos, correo;

    public Jugador(int dni, int telefono, String nombres, String apellidos, String correo) {
        this.dni = dni;
        this.telefono = telefono;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.correo = correo;
    }

    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    public abstract double CalcularDescuento();
    
    public String VerInfo() {
    
        return "DNI: " + this.dni +
                "\nNombres: " + this.nombres +
                "\nApellidos: " + this.apellidos +
                "\nNúmero de teléfono: " + this.telefono +
                "\nCorreo electrónico: " + this.correo;
    
    }
    
}
