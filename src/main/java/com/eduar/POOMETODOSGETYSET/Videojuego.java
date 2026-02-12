package com.eduar.POOMETODOSGETYSET;

public class Videojuego {
 String titulo;
 Double precioBase = 500.000;
 int clasificacionEdad = 18;
 double nuevo_precio;

public Videojuego(String titulo){
    this.titulo = titulo;
}

public void calcularPrecioFinal(int edadCliente){
    if(edadCliente>60){
        nuevo_precio = precioBase - (precioBase/100)*50 ;
        System.out.println("Se aplica el 50 porciento de descuento al cliente  mayor de 60 años, su nuevo precio es " + nuevo_precio);
    }else if(edadCliente<clasificacionEdad){
        System.out.println("Venta Prohibida");
    }else{
        System.out.println("Venta sin descuentos " + precioBase);
    }
}

public static void main(String[] args) {
    Videojuego video1 = new Videojuego("Eduar Guerrero");
    video1.calcularPrecioFinal(19);
}

}
