package com.eduar.Encapsulamiento.ModificadorPublic.Tecnologia;

import java.util.Scanner;

import com.eduar.Encapsulamiento.ModificadorPublic.Tecnologia.Prueba4.Celular;
import com.eduar.Encapsulamiento.ModificadorPublic.Tecnologia.Prueba4.Venta;

public class Principal4 {

    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        System.out.print("Ingrese el nombre del celular: ");
        String n = lector.nextLine();

        System.out.print("¿El celular tiene alguna RAM? (si/no): ");
        String respuesta = lector.nextLine();

        Celular movil;

        if (respuesta.equalsIgnoreCase("si")) {
            System.out.print("Ingrese la RAM del celular: ");
            String r = lector.nextLine();

            movil = new Celular(n, r);
        } else {
            movil = new Celular(n);
        }

        System.out.print("Ingrese la cantidad de celulares ");
        int c = lector.nextInt();

        System.out.print("Ingrese el precio del celular ");
        double p = lector.nextDouble();

        Venta venta = new Venta(c, p);

        venta.clasificarEquipo(movil);
        venta.CalcularVenta(movil);

    }

}
