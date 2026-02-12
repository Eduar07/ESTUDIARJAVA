package com.eduar.Encapsulamiento.ModificadorPublic.SistemaNomina;

import java.util.Scanner;

import com.eduar.Encapsulamiento.ModificadorPublic.SistemaNomina.prueba2.Empleado;

public class Principal2 {
public static void main(String[] args) {
    
    Scanner lector = new Scanner(System.in);

    System.out.print("Ingrese el nombre del Empleado: ");
    String n = lector.nextLine();

    System.out.print("¿El empleado tiene sueldo? (si/no): ");
    String respuesta = lector.nextLine();

    Empleado persona;

    if(respuesta.equalsIgnoreCase("si")){
        System.out.print("Ingrese el sueldo del Empleado: ");
        double sueldo = lector.nextDouble();

        persona = new Empleado(n, sueldo);
    }else
    {
        persona = new Empleado(n);
    }

    persona.mostrarDatos();
}
}
