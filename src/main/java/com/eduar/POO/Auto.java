package com.eduar.POO;

public class Auto {

    String marca = "BMW";
    String modelo = "CRV";
    int anio = 2025;
    int numero_ruedas = 4;
    boolean camara= true;

    public void mostrarInfo(){
    System.out.println("Marca: " + marca);
    System.out.println("Modelo: " + modelo);
    System.out.println("Año: " + anio);
    System.out.println("Rueda: " + numero_ruedas);
    System.out.println("Camara: " + camara);
    }

    public void esNuevo(){
    if(anio>= 2022){
        System.out.println("El auto es nuevo");
    }else{
        System.out.println("El auto es viejo");
    }
}
    public static void main(String[] args) {
   Auto carro = new Auto();
   carro.mostrarInfo();
   carro.esNuevo();
}
}


