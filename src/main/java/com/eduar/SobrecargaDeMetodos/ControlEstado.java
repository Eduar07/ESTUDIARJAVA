package com.eduar.SobrecargaDeMetodos;

/*Ejercicio 7: Personaje de Videojuego (Control de Estado)
Aquí vamos a practicar algo muy importante: que un método pueda cambiar permanentemente el valor de un atributo.

Instrucciones:

Atributos: String nombre, int vida.

Constructor 1: Solo nombre (la vida se pone automáticamente en 100).

Constructor 2: nombre y vida personalizada.

Método: recibirDanio(int golpe).

Este método debe restar el valor de golpe a la vida.

Lógica: Si después del golpe la vida es menor o igual a 0, imprimir "GAME OVER". Si no, mostrar cuánta vida le queda. */


public class ControlEstado {

    String nombre;
    int vida;

    public ControlEstado (String nombre){
        this.nombre = nombre;
        this.vida = 100;
    }

    public ControlEstado(String nombre, int vida){
       this.nombre = nombre;
       this.vida = vida;
    }

   public void recibirDanio(int golpe) {
        if (golpe < 0) {
            System.out.println("No se permiten valores negativos");
            return; // Salimos del método para no procesar nada
        }

        // ¡ESTA ES LA LÍNEA CLAVE! 
        // Actualizamos la vida del personaje permanentemente
        this.vida = this.vida - golpe; 

        // Ahora evaluamos la vida restante, no el valor del golpe
        if (this.vida <= 0) {
            this.vida = 0; // Para que no muestre vida negativa como -20
            System.out.println(nombre + " -> GAME OVER. Vida: " + this.vida);
        } else {
            System.out.println(nombre + " recibió -" + golpe + " de daño. Vida restante: " + this.vida);
        }
    }

    public static void main(String[] args) {
        ControlEstado estado = new ControlEstado("Eduar Guerrero");
        estado.recibirDanio(90);
        estado.recibirDanio(5);
        estado.recibirDanio(1);
        ControlEstado estado2 = new ControlEstado("Andres mauricio", 30);
        estado2.recibirDanio(60);
    }

}
