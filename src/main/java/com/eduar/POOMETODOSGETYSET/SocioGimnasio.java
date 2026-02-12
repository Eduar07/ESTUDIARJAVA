package com.eduar.POOMETODOSGETYSET;

public class SocioGimnasio {
String nombre;
double peso;
double estatura;
public SocioGimnasio(String nombre, double peso, double estatura){
this.nombre = nombre;
this.peso = peso;
this.estatura = estatura;
}

// Un método que calcula y devuelve (no solo imprime)
    public double calcularIMC() {
        return this.peso / (this.estatura * this.estatura);
    }

    public void mostrarDiagnostico() {
        double imc = calcularIMC(); // Llamamos al método interno
        System.out.print(nombre + " tiene un IMC de " + String.format("%.2f", imc) + ": ");
        
        if (imc < 18.5) System.out.println("Bajo Peso");
        else if (imc <= 24.9) System.out.println("Peso Saludable");
        else System.out.println("Sobrepeso");
    }

public static void main(String[] args) {
    SocioGimnasio peso1 = new SocioGimnasio("Eduar guerrero", 78, 1.66);
    peso1.mostrarDiagnostico();
}
}

