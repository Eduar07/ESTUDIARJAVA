package com.eduar.Encapsulamiento.ModificadorPublic.SistemaNomina.prueba2;

public class Empleado {
String nombre;
double saldo;

public Empleado(String nombre){
   this.nombre = nombre;
   this.saldo = 0;
}


public Empleado(String nombre, double saldo){
    this.nombre = nombre;
    this.saldo = saldo;
}

 public void mostrarDatos(){
    System.out.println("Nombre: " + nombre);
    System.out.println("Saldo: " + saldo);
}

}
