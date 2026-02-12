package com.eduar.SobrecargaDeMetodos;
//sobrecarga de metodo constructores
public class Auto {
 String marca, modelo;
 int anio;
//metodos 1 sin parametros
 public Auto(){
    marca = "toyota";
    modelo = "corolla";
    anio = 2024;
 }

 //metodos 2 con parametros
 public Auto(String marca){
    this.marca = marca;
    this.modelo = "accodion";
    this.anio = 1998;
 }

 void mostrarInfo(){
    System.out.println(" Marca: " + marca + " Modelo: " + modelo + " Año: " + anio);
 }


 public static void main(String[] args) {
    Auto auto1 = new Auto();
    Auto auto2 = new Auto("Honda");
    auto1.mostrarInfo();
    auto2.mostrarInfo();
 }
}
