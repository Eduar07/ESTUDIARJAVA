package com.eduar.ColaboracionClases.ControldeGimnasio;

import java.util.Scanner;

class Socio {
    String nombre;
    String tipoMembresia;

    // Constructor 1: Solo nombre (pone estandar por defecto)
    public Socio(String nombre) {
        this.nombre = nombre;
        this.tipoMembresia = "estandar";
    }

    // Constructor 2: Nombre y membresía manual
    public Socio(String nombre, String tipoMembresia) {
        this.nombre = nombre;
        this.tipoMembresia = tipoMembresia;
    }
}

class Mantenimiento {
    int caloriasQuemadas;
    int minutos;

    public Mantenimiento(int caloriasQuemadas, int minutos) {
        this.caloriasQuemadas = caloriasQuemadas;
        this.minutos = minutos;
    }

    public void verificarRendimiento(Socio s) {
        System.out.println("Verificando rendimiento de: " + s.nombre);
        if (this.caloriasQuemadas > 500 && this.minutos < 30) {
            System.out.println("Rendimiento Elite");
        } else {
            System.out.println("Rendimiento Normal");
        }
    }

    public void socioVip(Socio s) {
        if (s.tipoMembresia.equalsIgnoreCase("vip")) {
            System.out.println("El socio es Vip: Tienes derecho a una proteina Gratis");
        } else {
            System.out.println("Gracias por preferirnos");
        }
    }
}

public class Principal {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        // 1. Pedir datos básicos
        System.out.print("Ingrese el nombre del socio: ");
        String s = lector.nextLine();
        
        System.out.print("¿Es socio VIP? (si/no): ");
        String respuesta = lector.nextLine();

        // AQUÍ ESTÁ EL CAMBIO SEGÚN TU LÓGICA DE NEGOCIO
        Socio persona; 
        
        if (respuesta.equalsIgnoreCase("si")) {
            // Usamos tu Constructor 2
            persona = new Socio(s, "vip");
        } else {
            // Usamos tu Constructor 1 (el que asigna "estandar" automáticamente)
            persona = new Socio(s);
        }

        // 2. Pedir datos del entrenamiento
        System.out.print("Ingrese las calorias quemadas: ");
        int c = lector.nextInt();
        System.out.print("¿Cuantos minutos gastados?: ");
        int min = lector.nextInt();

        Mantenimiento ejercicio = new Mantenimiento(c, min);

        // 3. Colaboración de clases
        ejercicio.verificarRendimiento(persona);
        ejercicio.socioVip(persona);

        lector.close();
    }
}