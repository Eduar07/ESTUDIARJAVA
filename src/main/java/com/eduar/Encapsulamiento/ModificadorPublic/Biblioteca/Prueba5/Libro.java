package com.eduar.Encapsulamiento.ModificadorPublic.Biblioteca.Prueba5;

public class Libro {
    String titulo;
    String autor;
    boolean estaprestado;

    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.estaprestado = false;
    }


    public Libro(String titulo, String autor, boolean estaprestado){
        this.titulo = titulo;
        this.autor = autor;
        this.estaprestado = estaprestado;
    }

    
}
