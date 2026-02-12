package com.eduar.Encapsulamiento.ModificadorPublic.Biblioteca.Prueba5;
import com.eduar.Encapsulamiento.ModificadorPublic.Biblioteca.Prueba5.Libro;
public class Prestamo {

    public void registarPrestado(Libro l){
         if(!l.estaprestado){
            l.estaprestado = true;
            System.out.println("Procesando... El libro " + l.titulo + " de " + l.autor + " ha sido prestado con èxito. ");
         }else{
            System.out.println("Error: El libro " + l.titulo + " ya se encuenta en manos de otro usuario. ");
        }
    }



}
