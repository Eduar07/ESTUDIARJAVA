package com.eduar.condicionales_if_else;
import javax.swing.JOptionPane;
/*Año Bisiesto (El reto de oro):

Crea Ejercicio05.java.

Pide un año (ej. 2024).

Lógica: Un año es bisiesto si es divisible por 4 Y (no es divisible por 100 O es divisible por 400).

Pista: Usa el operador módulo %. Ejemplo: año % 4 == 0. */
public class Ejercicio05 {

    public static void main(String[] args) {
        int anio;

    String anio1 = JOptionPane.showInputDialog(null, "Ingrese el año");
      anio = Integer.parseInt(anio1);
      if(anio % 4 == 0){
        System.out.println("El Año es bisciesto");
      }else{
                System.out.println("El Año no es bisciesto");
      }

    }
}
