package com.eduar.Encapsulamiento.ModificadorPublic.Tecnologia.Prueba4;

public class Celular {
  String marca;
  String RAM;

  public Celular(String marca){
    this.marca = marca;
    this.RAM= "4GB";
  }
  public Celular(String marca, String RAM){
    this.marca= marca;
    this.RAM = RAM;
  }

}
