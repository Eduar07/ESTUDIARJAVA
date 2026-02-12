package com.eduar.Metodos_Parametros;

public class ProductoInventario {

String nombre;
int stock = 100;


public ProductoInventario(String nombre){
    this.nombre = nombre;
}
public void setVender(int cantidadSolicitada){
  if(cantidadSolicitada<=stock){
    stock = stock - cantidadSolicitada;
    System.out.println("Venda de producto, realizada: " + nombre +" su nuevo stock es: " + stock);
  }else{
    System.out.println("No hay suficiente Stock");
  }
}

public static void main(String[] args) {
    ProductoInventario venta = new ProductoInventario("Eduard");
    venta.setVender(20);
    venta.setVender(60);
    venta.setVender(21);
}

}
