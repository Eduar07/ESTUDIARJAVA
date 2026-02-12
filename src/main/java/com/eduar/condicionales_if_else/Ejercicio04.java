package com.eduar.condicionales_if_else;

import javax.swing.JOptionPane;

/*Clasificador de Triángulos (Lógica Geométrica):

Crea Ejercicio04.java.

Pide los 3 lados de un triángulo (lado A, B y C).

Lógica:

Si los tres lados son iguales -> "Equilátero".

Si solo dos son iguales -> "Isósceles".

Si todos son distintos -> "Escaleno". */
public class Ejercicio04 {

    public static void main(String[] args) {
        int lado1;
        int lado2;
        int lado3;

    String nota1 = JOptionPane.showInputDialog(null, "Ingrese el lado 1");
    lado1 = Integer.parseInt(nota1);
    String nota2 = JOptionPane.showInputDialog(null, "Ingrese el lado 2");
    lado2 = Integer.parseInt(nota2);
    String nota3 = JOptionPane.showInputDialog(null, "Ingrese el lado 3");
    lado3 = Integer.parseInt(nota3);
   if (lado1 == lado2 && lado2 == lado3) {
    System.out.println("Equilátero");
} else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
    System.out.println("Isósceles");
} else {
    System.out.println("Escaleno");
}
    }
}


