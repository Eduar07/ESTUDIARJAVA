package com.eduar.ColaboracionClases.TallerMecanico;

import java.util.Scanner;

class Vehiculo { // Nota: Clase con Mayúscula inicial por convención
    String placa;
    String marca;

    public Vehiculo(String placa) {
        this.placa = placa;
        this.marca = "Genérica";
    }

    public Vehiculo(String placa, String marca) {
        this.placa = placa;
        this.marca = marca;
    }
}

class Reparacion {
    double costoReparacion;
    String descripcion;

    public Reparacion(double costoReparacion, String descripcion) {
        this.costoReparacion = costoReparacion;
        this.descripcion = descripcion;
    }

    public void evaluarGravedad() { // Ya no necesita recibir 'costo' por parámetro
        System.out.println("--- Reporte de Reparación ---");
        System.out.println("Descripción: " + this.descripcion);
        if (this.costoReparacion > 500) {
            System.out.println("Estado: GRAVE (Costo: $" + this.costoReparacion + ")");
        } else {
            System.out.println("Estado: MANTENIMIENTO (Costo: $" + this.costoReparacion + ")");
        }
    }
}

public class Principal {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        // --- PASO 1: Pedir datos del Vehículo ---
        System.out.println("Ingrese la placa del vehiculo:");
        String p = lector.nextLine(); // Usamos nextLine para evitar errores con espacios
        System.out.println("Ingrese la marca del vehiculo:");
        String m = lector.nextLine();

        Vehiculo miAuto = new Vehiculo(p, m);

        // --- PASO 2: Pedir datos de la Reparación ---
        System.out.println("¿Cual es el costo de la reparacion?");
        double costo = lector.nextDouble();
        lector.nextLine(); // Limpiar el buffer después de un número

        System.out.println("Escriba una breve descripcion del daño:");
        String desc = lector.nextLine();

        Reparacion miReparacion = new Reparacion(costo, desc);

        // --- PASO 3: Mostrar la Colaboración ---
        System.out.println("\nRESUMEN DEL TALLER:");
        System.out.println("Vehiculo: " + miAuto.marca + " | Placa: " + miAuto.placa);
        miReparacion.evaluarGravedad();
        
        lector.close();
    }
}