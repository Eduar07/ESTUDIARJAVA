package com.eduar.Encapsulamiento.ModificadorPrivated.RedSocial.Main;

import com.eduar.Encapsulamiento.ModificadorPrivated.RedSocial.Validador.Validador;

import java.util.Scanner;

import com.eduar.Encapsulamiento.ModificadorPrivated.RedSocial.Perfiles.Usuario;

public class Principal {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        System.out.print("Ingrese el nombre del usuario: ");
        String nam = lector.nextLine();

        System.out.print("Ingrese la edad: ");
        int not = lector.nextInt();
        lector.nextLine();

        Usuario usuario = new Usuario(nam, not);


        System.out.println("\n--- Resumen del Usuario ---");
        System.out.println("Modelo: " + usuario.getNickame());
        System.out.println("Edad: $" + usuario.getEdad());

       
        Validador valida = new Validador();

        valida.verificarAcceso(usuario);
        lector.close();

    }
}
