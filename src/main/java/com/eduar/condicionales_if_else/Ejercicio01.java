package com.eduar.condicionales_if_else;

/*Crea una clase Ejercicio01.java.

Pide una contraseña al usuario (usa JOptionPane).

Lógica: Si la contraseña es "Java123" Y el nombre de usuario es "admin", mostrar "Acceso concedido". De lo contrario, mostrar "Datos incorrectos".

Pista: Para comparar Strings en Java usa .equals(), no ==. Ejemplo: user.equals("admin").*/
import javax.swing.JOptionPane;

public class Ejercicio01 {

    String nombre = "admin";
    String Contrasena_correcta = "Java123";

    String usuario;
    String contrasena;
  public static void main(String[] args) {
    
    String usuario = JOptionPane.showInputDialog(null, "Ingrese su nombre:");
    String contrasena= JOptionPane.showInputDialog(null, "Ingresa tu contraseña...");
  if(usuario.equals("admin") && contrasena.equals("Java123")) {
        System.out.println("Bienvenido al sistema");
  }else{
        System.out.println("El nombre o contraseña incorrectas");
  } 
}

}
