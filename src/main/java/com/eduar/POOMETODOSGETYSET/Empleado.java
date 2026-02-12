package com.eduar.POOMETODOSGETYSET;

public class Empleado {

    String nombre;
    double sueldoBase;
    int ventasRealizadas;

    public Empleado(String nombre, double sueldoBase, int ventasRealizadas){
        this.nombre = nombre;
        this.sueldoBase = sueldoBase;
        this.ventasRealizadas = ventasRealizadas;
    }

    public void Obtenerbono(int ventas){
        if(ventas>100){
            sueldoBase = sueldoBase + sueldoBase/100 *15;
            System.out.println("Su nuevo sueldo, obteniendo el 15 porciento de descuento es " + sueldoBase);
        }else{
            System.out.println("Su sueldo es " + sueldoBase);
        }
    }

    public static void main(String[] args) {
        Empleado person = new Empleado("eduar", 5000000, 99);
        person.Obtenerbono(101);
    }
}
