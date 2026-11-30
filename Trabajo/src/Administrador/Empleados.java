package Administrador;

public abstract class Empleados implements Autenticable, ControlRol {
    
    protected int dni;
    protected String nombres, apellidos, usuario, contra, rol;

    public Empleados(int dni, String nombres, String apellidos, String usuario, String contra, String rol) {
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.usuario = usuario;
        this.contra = contra;
        this.rol = rol;
    }

    // RF10: el usuario no distingue mayusculas; la contraseña si
    public boolean autenticar(String usuario, String contrasena) {
        return this.usuario.equalsIgnoreCase(usuario) && this.contra.equals(contrasena);
    }

    // Cada rol responde distinto (polimorfismo)
    public abstract boolean tienePermiso(String opcion);

    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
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

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContra() {
        return contra;
    }

    public void setContra(String contra) {
        this.contra = contra;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
    
    public String VerInfo() {
    
        return "DNI: " + this.dni +
                "\nNombres: " + this.nombres +
                "\nApellidos: " + this.apellidos +
                "\nUsuario: " + this.usuario +
                "\nContraseña: " + this.contra +
                "\nRol: " + this.rol;
        
    }
    
}
