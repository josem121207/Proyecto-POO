/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Administrador;

/**
 *
 * @author mathi
 */
public interface Autenticable {
    int MAX_INTENTOS = 3;

    boolean autenticar(String usuario, String contrasena);
}
