package com.eduar.Encapsulamiento.ModificadorPublic.ControldeVuelos.prueba3;
import com.eduar.Encapsulamiento.ModificadorPublic.ControldeVuelos.prueba3.Avion;

public class Vuelo {
  String origen;
  String destino;
  int pasajerosDeseados;


  public Vuelo(String origen, String destino, int pasajerosDeseados){
    this.origen = origen;
    this.destino = destino;
    this.pasajerosDeseados = pasajerosDeseados;
  }

  public void verificarDisponibilidad(Avion a) {
        System.out.println("\n--- Verificando Vuelo de " + origen + " a " + destino + " ---");
        
        if (this.pasajerosDeseados <= a.capacidadPasajeros) {
            System.out.println("Vuelo CONFIRMADO en el modelo: " + a.modelo);
            int libres = a.capacidadPasajeros - this.pasajerosDeseados;
            System.out.println("Asientos que quedarán libres: " + libres);
        } else {
            System.out.println("Vuelo CANCELADO. El avion " + a.modelo + " solo tiene capacidad para " + a.capacidadPasajeros);
        }
    }
}
