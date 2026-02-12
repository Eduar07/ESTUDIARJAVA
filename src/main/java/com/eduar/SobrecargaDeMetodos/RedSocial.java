package com.eduar.SobrecargaDeMetodos;
/*Perfil de Usuario (Red Social)
Constructor 1: Solo nombre y correo.

Constructor 2: Nombre, correo y edad.

Método: esMenorDeEdad(). Si no tiene edad (es 0), mostrar "Dato no disponible". */

public class RedSocial {

    String nombre;
    String correo;
    int edad;

    public RedSocial(String nombre, String correo) {
        this.nombre = nombre;
        this.correo = correo;
    }

    public RedSocial(String nombre, String correo, int edad){
        this.nombre = nombre;
        this.correo = correo;
        this.edad = edad;
    }

    public void esMenorDeEdaD(){
       if(this.edad==0){
        System.out.println("Usuario: " + nombre + " Dato no disponible(Edad no registrada).\");");
       }else if (this.edad < 18) {
            System.out.println("Usuario: " + nombre + " -> Es menor de edad (" + edad + " años).");
        } else {
            System.out.println("Usuario: " + nombre + " -> Es mayor de edad (" + edad + " años).");
        }
    }

    public static void main(String[] args) {
        RedSocial social = new RedSocial("Eduar", "eduarguerrero@gmail.com");
        social.esMenorDeEdaD();

        RedSocial social2 = new RedSocial("andres", "andres@gmail.com", 24);
    social2.esMenorDeEdaD();
    }

}
