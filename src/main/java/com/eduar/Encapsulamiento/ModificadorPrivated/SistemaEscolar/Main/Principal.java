package com.eduar.Encapsulamiento.ModificadorPrivated.SistemaEscolar.Main;
import com.eduar.Encapsulamiento.ModificadorPrivated.SistemaEscolar.academicos.Estudiante;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
          Scanner lector = new Scanner(System.in);

        System.out.print("Ingrese el nombre del estudiante: ");
        String nam = lector.nextLine();

        System.out.print("Ingrese la nota: ");
        double not = lector.nextDouble();
        lector.nextLine(); // Limpiar buffer

        // Creamos el objeto usando el constructor con precio
        Estudiante alumno = new Estudiante(nam, not);

        // --- PRUEBA DE FUEGO ---
        // Intentar leer directamente daría error: System.out.println(miCel.precio); 
        
        System.out.println("\n--- Resumen de Estudiante ---");
        System.out.println("Modelo: " + alumno.getNombre());
        System.out.println("Nota final en sistema: $" + alumno.getNotaFinal());

        // Intentamos cambiar el precio a un valor negativo usando el Setter
        System.out.println("\nIntentando hackear la nota 10.0...");
        alumno.setNotaFinal(10);
        
        System.out.println("Nota después del intento: $" + alumno.getNotaFinal());

        lector.close();
    }

}
