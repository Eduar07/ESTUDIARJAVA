package com.eduar.Encapsulamiento.ModificadorProtected.paquete1;

public class Animal {
    public String nombre = "Pelula";

    protected void camina() {
        System.out.println("Este aninal camina");
    }
    public void maulla() {
        System.out.println("El gato maulla");
    }
}