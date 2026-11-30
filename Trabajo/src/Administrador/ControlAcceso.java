/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Administrador;

/**
 *
 * @author mathi
 */
public class ControlAcceso {
    private GestionEmpleados empleados;
    private int intentosFallidos;
    private Empleados usuarioActual;

    public ControlAcceso(GestionEmpleados empleados) {
        this.empleados = empleados;
        this.intentosFallidos = 0;
        this.usuarioActual = null;
    }

    // Devuelve un mensaje de error, o "" si los datos estan completos
    public String validarCampos(String usuario, String contrasena) {
        if(usuario.trim().equals("") && contrasena.equals("")) {
            return "Ingrese su usuario y contraseña.";
        }
        if(usuario.trim().equals("")) {
            return "Ingrese su usuario.";
        }
        if(contrasena.equals("")) {
            return "Ingrese su contraseña.";
        }
        return "";
    }

    // Devuelve el empleado si las credenciales son correctas; si no, null
    public Empleados iniciarSesion(String usuario, String contrasena) {
        if(estaBloqueado()) {
            return null;
        }
        for(int i = 0; i < empleados.getCantidad(); i++) {
            Empleados e = empleados.obtener(i);
            if(e.autenticar(usuario.trim(), contrasena)) {
                intentosFallidos = 0;
                usuarioActual = e;
                return e;
            }
        }
        intentosFallidos++;
        return null;
    }

    public void cerrarSesion() {
        usuarioActual = null;
        intentosFallidos = 0;
    }

    public int getIntentosRestantes() {
        return Autenticable.MAX_INTENTOS - intentosFallidos;
    }

    public boolean estaBloqueado() {
        return intentosFallidos >= Autenticable.MAX_INTENTOS;
    }

    public Empleados getUsuarioActual() {
        return usuarioActual;
    }

    // Segunda verificacion: cada ventana puede preguntar antes de abrirse
    public boolean puedeAcceder(String opcion) {
        return usuarioActual != null && usuarioActual.tienePermiso(opcion);
    }
}