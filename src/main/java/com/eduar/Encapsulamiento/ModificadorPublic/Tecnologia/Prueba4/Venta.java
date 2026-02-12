package com.eduar.Encapsulamiento.ModificadorPublic.Tecnologia.Prueba4;



public class Venta {
    int cantidad;
    double precio;

    public Venta(int cantidad, double precio){
        this.cantidad = cantidad;
        this.precio = precio;
    }

    public void clasificarEquipo(Celular c){
        if(c.RAM.equalsIgnoreCase("8GB")){
            System.out.println("El equipo " + c.marca + " es de Gama Alta");
        }else{
            System.out.println("El equipo " + c.marca + " es de GAMA Media");
        }
    }

    public void CalcularVenta(Celular c){
        double total = this.cantidad*this.precio;
        System.out.println("El valor total del " + c.marca + " es " + total);
    }
}
