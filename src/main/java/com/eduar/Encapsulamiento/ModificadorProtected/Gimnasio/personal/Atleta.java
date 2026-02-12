package com.eduar.Encapsulamiento.ModificadorProtected.Gimnasio.personal;

public class Atleta {
String nombre;
int horasEntrenamiento;


public Atleta(String nombre, int horasEntrenamiento){
    this.nombre = nombre;
    this.horasEntrenamiento = horasEntrenamiento;
}
protected void realizarEsfuerzo(){
  System.out.println("El atleta " + nombre + " esta dando su maximo esfuerzo");   
}

}
