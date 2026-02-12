package com.eduar.SobrecargaDeMetodos;

/*Producto de Tienda (Control de Precios)
Constructor 1: Nombre y precio base.

Constructor 2: Nombre, precio base y porcentaje de descuento.

Método: calcularPrecioFinal(). Debe aplicar el descuento si existe. */
public class ControlPrecios {

    String nombre;
    double precio;
    double porcentaje;

    public ControlPrecios(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public ControlPrecios(String nombre, double precio, double porcentaje) {
        this.nombre = nombre;
        this.precio = precio;
        this.porcentaje = porcentaje;
    }

    public void calcularPrecioFinal() {
        if (this.porcentaje == 0) {
            System.out.println("El Descuento no Existe " + this.nombre);
        } else {
            double descuento = (this.precio / 100 * this.porcentaje);
            double total = this.precio - descuento;
            System.out.println("El Descuento es : " + descuento + " y su valor total a pagar es: " + total);
        }
    }

    public static void main(String[] args) {
        ControlPrecios precio = new ControlPrecios("Eduar", 6);
        precio.calcularPrecioFinal();
        ControlPrecios precio2 = new ControlPrecios("Andre", 300000, 20);
        precio2.calcularPrecioFinal();
    }

}
