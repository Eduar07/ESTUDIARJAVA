package com.eduar.Encapsulamiento.ModificadorProtected.Banco.Seguridad;

public class Boveda {
    public String nombreBoveda;
    protected double saldo;

    public Boveda(String nombreBoveda, double saldo) {
        this.nombreBoveda = nombreBoveda;
        this.saldo = saldo;

    }

    protected void abrirPuertaAcero() {
        System.out.println("Cajas de seguridad expuestas. Saldo total Disponible " + saldo);

    }
}
