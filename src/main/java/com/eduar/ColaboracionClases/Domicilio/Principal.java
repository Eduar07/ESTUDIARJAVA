package com.eduar.ColaboracionClases.Domicilio;
/*Ejercicio 4: Pedido a Domicilio (Delivery)
El Objetivo: Crear un sistema donde el costo del envío dependa de la distancia, y el ticket muestre información 
de dos clases diferentes trabajando juntas.

1. Clase Restaurante
Atributos: String nombre, String categoriaComida (ej: Italiana, Mexicana, Rápida).

Constructor 1: Recibe solo el nombre (la categoría por defecto será "General").

Constructor 2: Recibe nombre y categoriaComida.

2. Clase Pedido
Atributos: double precioComida, double distanciaKm.

Constructor: Recibe ambos atributos.

Método generarFactura(Restaurante r):

Debe recibir el objeto de la clase Restaurante como parámetro (Colaboración).

Debe imprimir el nombre del restaurante y su categoría.

Lógica de envío: * Si la distanciaKm es mayor a 5.0 km, el costo total es precioComida + 8.0 (8 dólares de envío).

Si es 5.0 km o menos, el envío es gratis (solo paga el precioComida).

Debe imprimir el desglose: Subtotal, Costo de Envío y Total Final.

3. Clase Principal (Tu reto)
Usa Scanner para pedir los datos.

Aplica la lógica: Pregunta al usuario si conoce la categoría del restaurante.

Si dice que no, usa el Constructor 1 de Restaurante.

Si dice que sí, pide la categoría y usa el Constructor 2.

Recuerda declarar la variable del objeto Restaurante antes del if. 

Lógica de envío: * Si la distanciaKm es mayor a 5.0 km, el costo total es precioComida + 8.0 (8 dólares de envío).
*/

import java.util.Scanner;

import com.eduar.Metodos_Parametros.Socio;

class Restaurante {
    String nombre;
    String categoriaComida;

    public Restaurante(String nombre) {
        this.nombre = nombre;
        this.categoriaComida = "General";
    }

    public Restaurante(String nombre, String categoriaComida) {
        this.nombre = nombre;
        this.categoriaComida = categoriaComida;
    }

}

class Pedido {
    double comidaprecio;
    double distanciaKm;

    public Pedido(double comidaprecio, double distanciaKm) {
        this.comidaprecio = comidaprecio;
        this.distanciaKm = distanciaKm;
    }

    public void generarFactura(Restaurante r) {
        double costoEnvio = 0;
        
        System.out.println("\n--- TICKET DE VENTA ---");
        System.out.println("Restaurante: " + r.nombre);
        System.out.println("Categoría: " + r.categoriaComida);
        
        // Lógica de envío basada SOLO en distancia como pedía el ejercicio
        if (this.distanciaKm > 5.0) {
            costoEnvio = 8.0;
        }

        double total = this.comidaprecio + costoEnvio;

        System.out.println("Subtotal comida: $" + this.comidaprecio);
        System.out.println("Costo de envío: $" + costoEnvio);
        System.out.println("TOTAL FINAL: $" + total);
    }

  }
public class Principal {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        System.out.print("Ingrese el nombre del restaurante: ");
        String nombreRes = lector.nextLine();

        System.out.print("¿Conoce la categoría? (si/no): ");
        String respuesta = lector.nextLine();

        Restaurante plato; // DECLARACIÓN (Muy bien hecho)

        if (respuesta.equalsIgnoreCase("si")) {
            System.out.print("Ingrese el nombre de la categoría: ");
            String cat = lector.nextLine(); // Pedimos la categoría real
            plato = new Restaurante(nombreRes, cat);
        } else {
            plato = new Restaurante(nombreRes);
        }

        System.out.print("Ingrese la distancia de envío (Km): ");
        double d = lector.nextDouble();

        System.out.print("Ingrese el valor del plato: ");
        double p = lector.nextDouble();

        Pedido vale = new Pedido(p, d);
        
        // Llamamos a la colaboración
        vale.generarFactura(plato);

        lector.close();
    }
}