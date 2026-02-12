package com.eduar.POO;

public class CuentaBancaria {
 double saldo = 5000000;

 public void depositar(double deposito){
    saldo = saldo + deposito;
     System.out.println("Depositastes: " + deposito + " Tu nuevo saldo es "+ saldo);
 }

 public void retirar(double retiro){
    saldo = saldo - retiro;
    System.out.println("Retirastes:  " + retiro + " Tu nuevo saldo es " + saldo);
 }

public static void main(String[] args) {
    CuentaBancaria cuenta = new CuentaBancaria();
    cuenta.depositar(350000);
    cuenta.retirar(32000);
}
}
