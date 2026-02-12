package com.eduar.Encapsulamiento.ModificadorPrivated.CajaFuerte.main;

import java.util.Scanner;

import com.eduar.Encapsulamiento.ModificadorPrivated.CajaFuerte.Seguridad.CajaFuerte;

public class Principal {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        System.out.print("Ingrese el dinero que desea guardar: ");
        double d = lector.nextDouble();

        lector.nextLine();

        System.out.print("Ingrese la clave que desea asignar: ");
        String n = lector.nextLine();

        lector.nextLine();

        CajaFuerte lugar = new CajaFuerte(d, n);
        System.out.println("Dinero en cuenta: " + lugar.getDinero());

        System.out.println("\nIntentando cambiar clave a '123'...");
        lugar.setClave("123");
        lector.close();
    }
}