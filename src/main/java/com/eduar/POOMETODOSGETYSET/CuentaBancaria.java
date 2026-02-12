package com.eduar.POOMETODOSGETYSET;

public class CuentaBancaria {
    int saldoActual = 500000;
    int pin = 1234;

    public CuentaBancaria(){

    }

    public void retirarDinero(double monto, int pinIngresado){
       if(monto<0){
        System.out.println("Porfavor digita numeros positivos");
       }else if(monto<=saldoActual && pinIngresado==pin){
        saldoActual -= monto;
        System.out.println("Transacion exitosa, Retirastes : " + monto + " Su nuevo saldo es " + saldoActual);
       }else{
        System.out.println("Transaction failed, estas ingresando mal tu pin o no tienes fondos suficientes");
       }
       }

       public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria();
        cuenta.retirarDinero(400000, 1234);
       }
    }

