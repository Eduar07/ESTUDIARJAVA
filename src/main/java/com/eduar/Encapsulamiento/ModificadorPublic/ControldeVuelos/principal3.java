package com.eduar.Encapsulamiento.ModificadorPublic.ControldeVuelos;

import java.util.Scanner;

import com.eduar.Encapsulamiento.ModificadorPublic.ControldeVuelos.prueba3.Avion;
import com.eduar.Encapsulamiento.ModificadorPublic.ControldeVuelos.prueba3.Vuelo;

public class principal3 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        System.out.print("Nombre del modelo del avion: ");
        String mod = lector.nextLine();
        System.out.print("¿Desea ingresar capacidad manual? (si/no): ");
        String r = lector.nextLine();

        Avion miAvion;
        if (r.equalsIgnoreCase("si")) {
            System.out.print("Ingrese capacidad: ");
            int cap = lector.nextInt();
            miAvion = new Avion(mod, cap);
        } else {
            miAvion = new Avion(mod);
        }

        System.out.print("\nIngrese origen: ");
        String ori = lector.nextLine();
        System.out.print("Ingrese destino: ");
        String des = lector.nextLine();
        System.out.print("Pasajeros que quieren viajar: ");
        int pasajeros = lector.nextInt();

        Vuelo miVuelo = new Vuelo(ori, des, pasajeros);

        // 3. COLABORACIÓN: El vuelo revisa al avion
        miVuelo.verificarDisponibilidad(miAvion);

        lector.nextLine();

    }

}
