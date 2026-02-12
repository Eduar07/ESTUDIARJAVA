package com.eduar.Encapsulamiento.ModificadorPrivated.Controlventarios.productos;

public class Celular {
    // 1. Atributos provados: Nadie fuera de esta clase
    // puede verlos
    private String modelo;
    private double precio;
    // sobrecarga de contructores

    public Celular(String modelo) {
        this.modelo = modelo;
        this.precio = 0.0;
    }

    public Celular(String modelo, double precio) {
        this.modelo = modelo;
        setPrecio(precio);
    }

    public String getModelo() {
        return modelo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double nuevoPrecio) {
        if (nuevoPrecio > 0) {
            this.precio = nuevoPrecio;
        }else {
            System.out.println("-- ERROR: El precio " + nuevoPrecio + "es invalido se asignarà  0.0");
            this.precio = 0.0;
        }
    }

}
