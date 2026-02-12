package com.eduar.POOMETODOSGETYSET;

public class Persona {
String nombre = "Jose";
int edad = 30;
double peso = 86.30;
boolean soltero = true;


// crear metodo get

String DimeNombre(){
    return nombre + "Esta aprendiendo Java";
}

int DimeEdad(){
    return edad;
}

//crear metodo set
void DimePeso(){
    if(peso>70 && edad>30){
        System.out.println(nombre + " Debe hacer ejercicio");
    }else{
        System.out.println("Necesita una novia");
    }if(soltero){
        System.out.println("Necesita una novia");
    }else{
        System.out.println("Cuida a tu pareja");
    }
}

public static void main(String[] args) {
    Persona persona1 = new Persona();
    System.out.println("Nombre : " + persona1.nombre);
    System.out.println(persona1.DimeNombre() + "Edad: " + persona1.DimeEdad());
    persona1.DimePeso();
}

}
