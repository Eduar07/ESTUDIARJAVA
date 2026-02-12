package com.eduar.ColaboracionClases.CompradeCine;
import java.util.Scanner;

class Pelicula {
    String titulo;
    int clasificacionEdad;

    // Constructor sobrecargado 1: Título solo (asumimos clasificación para todos: 0)
    public Pelicula(String titulo) {
        this.titulo = titulo;
        this.clasificacionEdad = 0;
    }

    // Constructor sobrecargado 2: Título y edad mínima
    public Pelicula(String titulo, int clasificacionEdad) {
        this.titulo = titulo;
        this.clasificacionEdad = clasificacionEdad;
    }
}

class Entrada {
    double precio;
    int cantidadTickets;
    int edadCliente; // Atributo extra para poder validar contra la película

    public Entrada(double precio, int cantidadTickets, int edadCliente) {
        this.precio = precio;
        this.cantidadTickets = cantidadTickets;
        this.edadCliente = edadCliente;
    }

    // Método de Colaboración: Recibe el objeto Pelicula
    public void validarIngreso(Pelicula p) {
        System.out.println("\n--- Verificando Película: " + p.titulo + " ---");
        if (this.edadCliente >= p.clasificacionEdad) {
            System.out.println("Resultado: El cliente puede ingresar.");
        } else {
            System.out.println("Resultado: No tiene la edad suficiente. Mínimo: " + p.clasificacionEdad);
        }
    }

    public void calcularTotal(boolean esDiaDeDescuento) {
        double subtotal = this.precio * this.cantidadTickets;
        
        if (esDiaDeDescuento) {
            double totalConDescuento = subtotal * 0.5;
            System.out.println("Día de descuento (50%): Aplicado.");
            System.out.println("Total a pagar por " + cantidadTickets + " tickets: $" + totalConDescuento);
        } else {
            System.out.println("Sin descuento.");
            System.out.println("Total a pagar por " + cantidadTickets + " tickets: $" + subtotal);
        }
    }
}

public class Principal {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        // 1. Datos de la Película
        System.out.print("Ingrese el nombre de la película: ");
        String tit = lector.nextLine();
        System.out.print("Ingrese la clasificación de edad: ");
        int edadMin = lector.nextInt();
        Pelicula peli = new Pelicula(tit, edadMin);

        // 2. Datos de la Entrada
        System.out.print("Ingrese el precio del ticket: ");
        double precioT = lector.nextDouble();
        System.out.print("¿Cuántos tickets desea comprar?: ");
        int cant = lector.nextInt();
        System.out.print("Ingrese su edad: ");
        int miEdad = lector.nextInt();

        Entrada miEntrada = new Entrada(precioT, cant, miEdad);

        // 3. Ejecución de la lógica colaborativa
        miEntrada.validarIngreso(peli);
        
        System.out.print("¿Es día de descuento? (true/false): ");
        boolean promo = lector.nextBoolean();
        miEntrada.calcularTotal(promo);

        lector.close();
    }
}