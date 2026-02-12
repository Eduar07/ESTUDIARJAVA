package com.eduar.Encapsulamiento.ModificadorProtected.Seguridad.usuario;

import java.util.Scanner;
import com.eduar.Encapsulamiento.ModificadorProtected.Seguridad.Dispositivos.Alarma;
import com.eduar.Encapsulamiento.ModificadorProtected.Seguridad.Dispositivos.Centralita;

public class Principal {
  public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        System.out.print("Indicame el nombre de la zona a proteger ");
        String z = lector.nextLine();

        System.out.print("¿Desea activar el sensor de movimiento? (si/no): ");
        String respuesta = lector.nextLine();

        Alarma alarma;

        if (respuesta.equalsIgnoreCase("si")) {
            alarma = new  Alarma(z, true);
        } else {
            alarma = new Alarma(z);
        }
        
        Centralita central = new Centralita();
        central.monitorear(alarma);
  }
}
