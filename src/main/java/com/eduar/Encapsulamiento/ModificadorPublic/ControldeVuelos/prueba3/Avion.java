package com.eduar.Encapsulamiento.ModificadorPublic.ControldeVuelos.prueba3;

public class Avion {
String modelo;
int capacidadPasajeros;

public Avion(String modelo){
    this.modelo = modelo;
    this.capacidadPasajeros = 100;
}

public Avion(String modelo, int capacidadPasajeros){
    this.modelo = modelo;
    this.capacidadPasajeros = capacidadPasajeros;
}

}
