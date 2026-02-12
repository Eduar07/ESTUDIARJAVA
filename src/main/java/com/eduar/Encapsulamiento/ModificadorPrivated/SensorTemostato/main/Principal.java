package com.eduar.Encapsulamiento.ModificadorPrivated.SensorTemostato.main;

import com.eduar.Encapsulamiento.ModificadorPrivated.SensorTemostato.Sensores.Termostato;

import java.util.Scanner;



public class Principal {
 public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        System.out.print("Ingrese la temperatura: ");
        double nam = lector.nextDouble();

        lector.nextLine(); 

        Termostato Tempe = new Termostato(nam);
 
        Tempe.setTemperatura(150);

        lector.close();
    }

}
