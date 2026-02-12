package com.eduar.SobrecargaDeMetodos;

public class PedidoPizza {

    String tamanio;
    double precioBase;
    int ingredientesExtra;


    public PedidoPizza(String tamanio) {
        this.tamanio = tamanio;
        this.ingredientesExtra = 0;
        asignarPrecioBase(tamanio);
    }

    public PedidoPizza(String tamanio, int ingredientesExtra) {
        this.tamanio = tamanio;
        this.ingredientesExtra = ingredientesExtra;
        asignarPrecioBase(tamanio);
    }

  private void asignarPrecioBase(String tamanio) {
        if (tamanio.equalsIgnoreCase("pequeña")) {
            this.precioBase = 10.0;
        } else if (tamanio.equalsIgnoreCase("mediana")) {
            this.precioBase = 15.0;
        } else if (tamanio.equalsIgnoreCase("grande")) {
            this.precioBase = 20.0;
        } else {
            this.precioBase = 0;
            System.out.println("Tamaño no válido");
        }
    }

    public void mostrarTicket() {
        double costoExtras = this.ingredientesExtra * 2.0;
        double total = this.precioBase + costoExtras;

        System.out.println("----- TICKET DE PIZZA -----");
        System.out.println("Tamaño: " + this.tamanio);
        System.out.println("Precio Base: $" + this.precioBase);
        System.out.println("Ingredientes Extra: " + this.ingredientesExtra + " (+$" + costoExtras + ")");
        System.out.println("TOTAL A PAGAR: $" + total);
        System.out.println("---------------------------");
    }
public static void main(String[] args) {
        // Ejemplo 1: Solo tamaño
        PedidoPizza p1 = new PedidoPizza("Grande");
        p1.mostrarTicket();

        // Ejemplo 2: Tamaño y 3 ingredientes extra
        PedidoPizza p2 = new PedidoPizza("Pequeña", 3);
        p2.mostrarTicket();
    }
}


