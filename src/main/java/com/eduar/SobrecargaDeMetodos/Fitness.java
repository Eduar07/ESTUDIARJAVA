package com.eduar.SobrecargaDeMetodos;

public class Fitness {


    String marca;
    int pasosActuales;

    public Fitness(String marca){
        this.marca = marca;
        this.pasosActuales = 0;
    }

    public Fitness(String marca, int pasosIniciales){
        this.marca = marca;
        this.pasosActuales = pasosIniciales;
    }

   public void objetivoPasos(int meta) {
        System.out.println("Reloj " + marca + ":");
        
        if (this.pasosActuales >= meta) {
            System.out.println("¡Felicidades! Cumpliste la meta de " + meta + " pasos.");
        } else {
            int faltante = meta - this.pasosActuales; // Cálculo matemático
            System.out.println("Llevas " + pasosActuales + " pasos. Te faltan " + faltante + " para llegar a " + meta);
        }
        System.out.println("----------------------------");
    }

 public static void main(String[] args) {
        Fitness reloj1 = new Fitness("Apple Watch");
        reloj1.objetivoPasos(5000);

        Fitness reloj2 = new Fitness("Garmin", 8000);
        reloj2.objetivoPasos(10000); 
    }
}
