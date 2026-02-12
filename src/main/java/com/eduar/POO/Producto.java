package com.eduar.POO;

public class Producto {
  String nombre;
  double precio;
  double descuento;

  public  void precioFinal(double valor){
      if(valor>100){
        descuento = (valor/100) *10;
        valor = valor - descuento;
        System.out.println("Se aplico el 10 porciento al producto su nuevo precio es " + valor);

      }else{
        System.out.println("No aplica para descuento");
      }
  }

  public static void main(String[] args) {
    Producto producto = new Producto();
    producto.precioFinal(101);
  }
}
