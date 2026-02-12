package com.eduar.Metodos_Parametros;

public class Metodos_parametros {

int Sumar(int a, int b){
    return a + b;
}
int Restar(int a, int b){
    return a - b;
}
int multiplicacion(int a, int b, int c){
    return a * b * c;
}

double dividir(int a, int b){
    if(b!=0){
        return (double) a/b;
    }else{
        System.out.println("No se puede dividir entre 0");
    }
    return 0;
}

public static void main(String[] args) {
    Metodos_parametros operacion = new Metodos_parametros();
    System.out.println("Suma: " + operacion.Sumar(50,30));
    System.out.println("Resta: " + operacion.Restar(50,30));
    System.out.println("Multiplicacion: " + operacion.multiplicacion(50,30,56));
    System.out.println("Division: " + operacion.dividir(50,30));

}
}
