package com.eduar.Encapsulamiento.ModificadorPrivated.Controlventarios.main;
import com.eduar.Encapsulamiento.ModificadorPrivated.Controlventarios.productos.Celular;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        System.out.print("Ingrese el modelo del celular: ");
        String mod = lector.nextLine();

        System.out.print("Ingrese el precio: ");
        double pre = lector.nextDouble();
        lector.nextLine(); // Limpiar buffer

        // Creamos el objeto usando el constructor con precio
        Celular miCel = new Celular(mod, pre);

        // --- PRUEBA DE FUEGO ---
        // Intentar leer directamente daría error: System.out.println(miCel.precio); 
        
        System.out.println("\n--- Resumen de Inventario ---");
        System.out.println("Modelo: " + miCel.getModelo());
        System.out.println("Precio final en sistema: $" + miCel.getPrecio());

        // Intentamos cambiar el precio a un valor negativo usando el Setter
        System.out.println("\nIntentando hackear el precio a -50.0...");
        miCel.setPrecio(-50.0);
        
        System.out.println("Precio después del intento: $" + miCel.getPrecio());

        lector.close();
    }
}