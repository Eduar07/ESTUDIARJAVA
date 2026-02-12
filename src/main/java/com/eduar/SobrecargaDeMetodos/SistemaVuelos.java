package com.eduar.SobrecargaDeMetodos;

/*Sistema de Vuelos
Constructor 1: Destino.

Constructor 2: Destino y precio del boleto.

Método: aplicarImpuesto(double porcentaje). Suma el impuesto al precio. */
public class SistemaVuelos {

    String destino;
    double precioBoleto;

    public SistemaVuelos(String destino) {
        this.destino = destino;
    }

    public SistemaVuelos(String destino, double precioBoleto) {
        this.destino = destino;
        this.precioBoleto = precioBoleto;
    }

    public void aplicarImpuesto(double impuesto) {
        if (precioBoleto == 0) {
            System.out.println("El pasajero no ha comprado boleto ");
        } else {
            double Preciototal = precioBoleto + (precioBoleto / 100 * impuesto);
            System.out.println("El impuesto aplicado es: " + impuesto + " el valor total a pagar es: " + Preciototal);
        }
    }

    public static void main(String[] args) {
        SistemaVuelos vuelo = new SistemaVuelos("Armenia");
        vuelo.aplicarImpuesto(15);
        SistemaVuelos vuelo2 = new SistemaVuelos("Bucaramanga", 200000);
        vuelo2.aplicarImpuesto(20);
    }
}
