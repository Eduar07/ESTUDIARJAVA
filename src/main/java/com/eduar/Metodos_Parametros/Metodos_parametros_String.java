package com.eduar.Metodos_Parametros;

public class Metodos_parametros_String {


    void dameDatos(String nombre, int edad, double estatura){
        System.out.println("Nombre: " + nombre + " edad : " + edad + " Estatura " + estatura);
    }

    public static void main(String[] args) {
        Metodos_parametros_String persona = new Metodos_parametros_String();
        persona.dameDatos("Eduar", 43, 1.66);
    }
}
