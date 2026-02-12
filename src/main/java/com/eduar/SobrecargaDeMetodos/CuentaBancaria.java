package com.eduar.SobrecargaDeMetodos;

/*1. Cuenta Bancaria (El Clásico)
Constructor 1: Vacío (inicia con saldo 0).

Constructor 2: Recibe un saldo inicial.

Método: retirar(double cantidad). Solo resta si hay saldo suficiente. */

public class CuentaBancaria {

double saldo;

public CuentaBancaria(double saldo){
    this.saldo = saldo;
}

public CuentaBancaria(){
   saldo = 0;
}


public void retirar(double cantidad) {
        if (cantidad > saldo) {
            System.out.println("Error: Saldo insuficiente. Saldo actual: $" + saldo);
        } else {
            this.saldo -= cantidad; 
            System.out.println("Retiro exitoso de: $" + cantidad + ". Saldo restante: $" + this.saldo);
        }
    }

    public static void main(String[] args) {
        CuentaBancaria cuentaPobre = new CuentaBancaria();
        cuentaPobre.retirar(100); 

        CuentaBancaria cuentaAhorros = new CuentaBancaria(100000);
        cuentaAhorros.retirar(40000); 
    }
}

