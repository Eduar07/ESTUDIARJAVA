package com.eduar.Encapsulamiento.ModificadorProtected.TallerdeAutos.main;

import java.util.Scanner;
import com.eduar.Encapsulamiento.ModificadorProtected.TallerdeAutos.vehiculos.Auto;
import com.eduar.Encapsulamiento.ModificadorProtected.TallerdeAutos.vehiculos.Mecanico;

public class Principal {
    public static void main(String[] args) {
        
 Scanner lector = new Scanner(System.in);

        System.out.print("Ingrese la marca del vehiculo ");
        String n = lector.nextLine();

        System.out.print("¿Desea definir el estado del motor? (si/no): ");
        String respuesta = lector.nextLine();

        Auto carro;

        if (respuesta.equalsIgnoreCase("si")) {

            carro = new Auto(n, true);
        } else {
            carro = new Auto(n);
        }

       // PRUEBA DE PROTECTED:
        // carro.encenderMotor(); // <-- Si quitas el comentario, verás el error de compilación.
        Mecanico especialista = new Mecanico();

        especialista.realizarMantenimiento(carro);

        lector.close();

    }
    }

