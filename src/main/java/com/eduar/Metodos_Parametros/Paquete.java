
package com.eduar.Metodos_Parametros;

public class Paquete {
    int pesoKg;
    double precioPorKg = 5.0; // Definimos el precio base

    public Paquete(int pesoKg) {
        this.pesoKg = pesoKg;
    }

    public void calcularCosto(double distanciaKm) {
        double costoBase = this.pesoKg * this.precioPorKg;
        double recargoDistancia = 0;

        if (distanciaKm > 100) {
            recargoDistancia = 20.0;
        }

        double costoTotal = costoBase + recargoDistancia;
        System.out.println("Paquete de " + pesoKg + "kg a " + distanciaKm + "km.");
        System.out.println("Costo Final: $" + costoTotal);
    }

    public static void main(String[] args) {
        Paquete paquete = new Paquete(38);
        paquete.calcularCosto(120); // Probando con más de 100km
    }
}
