package com.eduar.Encapsulamiento.ModificadorProtected.CocinaSecreta.Cocina;
import com.eduar.Encapsulamiento.ModificadorProtected.CocinaSecreta.Cocina.Receta;

public class Receta {
 public String nombrePlato;
 
 public Receta(String nombrePlato){
    this.nombrePlato = nombrePlato;
 }
 
 protected void agregarIngredienteSecreto(){
    System.out.println("Plato: " + nombrePlato);
    System.out.println("Agregando pizca de java pura");
 }
 
}
