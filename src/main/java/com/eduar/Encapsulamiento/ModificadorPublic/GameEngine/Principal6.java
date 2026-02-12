package com.eduar.Encapsulamiento.ModificadorPublic.GameEngine;

import java.util.Scanner;

import com.eduar.Encapsulamiento.ModificadorPublic.GameEngine.Prueba6.Jugador;
import com.eduar.Encapsulamiento.ModificadorPublic.GameEngine.Prueba6.Partida;

public class Principal6 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        System.out.print("Ingrese el nombre del primer Jugador: ");
        String j1 = lector.nextLine();

        lector.nextLine();

        System.out.print("¿Desea ingresar el nivel manualmente? (si/no): ");
        String n1 = lector.nextLine();

        lector.nextLine();

        Jugador jugador1;

        if (n1.equalsIgnoreCase("si")) {
            System.out.print("Ingrese el nivel manualmente: ");
            int level = lector.nextInt();

            lector.nextLine();

            jugador1 = new Jugador(j1, level);
        } else {
            jugador1 = new Jugador(j1);
        }

        Jugador jugador2;

        System.out.print("Ingrese el nombre del segundo Jugador: ");
        String j2 = lector.nextLine();

        lector.nextLine();

        System.out.print("¿Desea ingresar el nivel manualmente? (si/no): ");
        String n2 = lector.nextLine();

        lector.nextLine();


        if (n2.equalsIgnoreCase("si")) {
            System.out.print("Ingrese el nivel manualmente: ");
            int level2 = lector.nextInt();

            jugador2 = new Jugador(j2, level2);
        } else {
            jugador2 = new Jugador(j2);
        }


        Partida partida = new Partida();

        partida.iniciarDuelo(jugador1, jugador2);

    }
}
