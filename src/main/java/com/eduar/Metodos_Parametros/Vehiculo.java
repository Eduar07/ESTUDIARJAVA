package com.eduar.Metodos_Parametros;

public class Vehiculo {
String placa;
int velocidadActual;

public Vehiculo(String placa, int velocidadActual){
this.placa = placa;
this.velocidadActual = velocidadActual;
}

public void multar(int limitePermitido){
if(velocidadActual>limitePermitido){
    System.out.println("Multado por exceso de velocidad");
}else{
    System.out.println("Buen conductor");
}
}
public static void main(String[] args) {
    Vehiculo auto = new Vehiculo("234RFE",80);
    auto.multar(70);
}

}
