package com.eduar.condicionales_if_else;

/*Crea Ejercicio02.java.

Pide el monto de una compra.

Lógica: * Si compra más de $100 -> 10% de descuento.

Si compra más de $500 -> 20% de descuento.

Si compra menos de $100 -> Sin descuento.

Muestra el precio final. */
import javax.swing.JOptionPane;

public class Ejercicio02 {

public static void main(String[] args) {
    int monto;
    int descuento;
    String monto1 = JOptionPane.showInputDialog(null, "Ingresa tu monto...");
    monto = Integer.parseInt(monto1);
  if(monto>100){
    descuento = (monto/100)*10;
    monto = (monto - descuento);
    System.err.println("Al producto se le aplico un 10 porciento de descuento, el valor a pagar es "+ monto);
  }else if(monto>500){
         descuento = (monto/100)*20;
    monto = (monto - descuento);
    System.err.println("Al producto se le aplico un 20 porciento de descuento, el valor a pagar es "+ monto);
    }else{
     System.err.println("Al producto no se le realizo ningun descuento porque compro menos de 100 dolares");
    }
   
  }

}


