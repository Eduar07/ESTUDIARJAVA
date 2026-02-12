package com.eduar.Encapsulamiento.ModificadorPrivated.Prueva;

import com.eduar.Encapsulamiento.ModificadorPrivated.TipoVehiculo;

public class Vehiculos {
 private String marca = "Audi";
 private int anio = 2024;
 
 void DatosVehiculos(){
    System.out.println("Marca: " + marca);
    System.out.println("Año " + anio);
 }

 public static void main(String[] args) {
    Vehiculos auto1 = new Vehiculos();
    TipoVehiculo auto2 = new TipoVehiculo();
    auto1.DatosVehiculos();
    System.out.println("Tipo: " + auto2.tipo1);
    System.out.println("Tipo: " + auto2.tipo2);

 }
}
