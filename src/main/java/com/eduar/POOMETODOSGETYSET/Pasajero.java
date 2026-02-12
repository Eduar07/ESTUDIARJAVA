package com.eduar.POOMETODOSGETYSET;

public class Pasajero {
String nombre;
double maletaKilos;
boolean tieneTransportes = true;

public void setpuedeViajar(double kilos, boolean tiene){
   if(kilos<23 && tiene == true){
    System.out.println("El pasajero puede viajar");
   }else if(kilos>23 && tiene == true){
    System.out.println("Debe pasar sobrecosto");
   }else{
    System.out.println("El pasajero no puede viajar no tiene pasaporte");
   }
}

public static void main(String[] args) {
    Pasajero peaje = new Pasajero();
    peaje.setpuedeViajar(28, true);
}

}
