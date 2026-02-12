package com.eduar.POO;

public class Persona {
String nombre;
int edad;


boolean esMayor(){
    return edad >= 18;
}


public static void main(String[] args) {
    Persona p = new Persona();
    p.esMayor();
    p.nombre = "Eduar humberto Guerrero vergel";
    p.edad = 12;
     if (p.esMayor()) {
            System.out.println(p.nombre + " es mayor de edad");
        } else {
            System.out.println(p.nombre + " es menor de edad");
        }

}

}
