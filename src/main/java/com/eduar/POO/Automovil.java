package com.eduar.POO;

public class Automovil {
    String marca = "honda";
    String modelo = "CRV";
    int anio = 2024;
    int cant_ruedad = 4;
    boolean camara = true;
 public static void main(String[] args) {
    
    Automovil auto1 = new  Automovil();
    Automovil auto2 = new Automovil();

    System.out.println("Marca: " + auto2.marca);
    System.out.println("Modelo: " + auto1.modelo);
    System.out.println("Año: " + auto1.anio);
    System.out.println("Rueda: " + auto1.cant_ruedad);
    System.out.println("Camara: " + auto1.camara);

 }
}
