package com.eduar.Encapsulamiento.ModificadorProtected.paquete2;

import com.eduar.Encapsulamiento.ModificadorProtected.paquete1.Animal;


public class Gato {
    public static void main(String[] args) {
        Animal gato1 = new Animal();
        gato1.maulla();
        System.out.println("Nombre: " + gato1.nombre);
    }
}


