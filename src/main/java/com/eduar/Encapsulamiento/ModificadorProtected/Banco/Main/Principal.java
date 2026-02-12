package com.eduar.Encapsulamiento.ModificadorProtected.Banco.Main;

import java.util.Scanner;

import com.eduar.Encapsulamiento.ModificadorProtected.Banco.Seguridad.Boveda;
import com.eduar.Encapsulamiento.ModificadorProtected.Banco.Seguridad.Gerente;

public class Principal {
public static void main(String[] args) {
    Scanner lector = new Scanner(System.in);

        System.out.print("Ingrese el nombre de la Boveda: ");
        String n = lector.nextLine();

        System.out.print("Ingrese el saldo de la boveda: ");
        double saldo = lector.nextDouble();

        Boveda lugar = new Boveda(n, saldo);

        lector.nextLine();

        System.out.print("Ingrese la clave ");
        String cla = lector.nextLine();

        
        lector.nextLine();
        Gerente gerente = new Gerente();
        gerente.intentarAcceeso(lugar, cla);
}
}
