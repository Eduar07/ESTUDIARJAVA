package com.eduar.Encapsulamiento.ModificadorPublic.Biblioteca;

import java.util.Scanner;

import com.eduar.Encapsulamiento.ModificadorPublic.Biblioteca.Prueba5.Libro;
import com.eduar.Encapsulamiento.ModificadorPublic.Biblioteca.Prueba5.Prestamo;

public class Principal5 {
 public static void main(String[] args) {
    Scanner lector = new Scanner(System.in);

        System.out.print("Escribe el Titulo del libro ");
        String t = lector.nextLine();
        System.out.print("Escribe el autor del libro ");
        String a = lector.nextLine();
        System.out.print("¿El Libro esta prestado? (si/no): ");
        String r = lector.nextLine();

        Libro libro;

        if (r.equalsIgnoreCase("si")) {            
            libro = new Libro(t, a, true);
        } else {
            libro = new Libro(t,a);
        }

       

        Prestamo p = new Prestamo();

        p.registarPrestado(libro);

        lector.nextLine();

 }
}
