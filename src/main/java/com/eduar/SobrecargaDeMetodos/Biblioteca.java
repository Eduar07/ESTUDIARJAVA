package com.eduar.SobrecargaDeMetodos;

public class Biblioteca{

String titulo;
int paginas;
String autor;

public Biblioteca(String titulo, String autor){
    this.titulo = titulo;
    this.autor = autor;
    this.paginas = 0;
}

public Biblioteca(String titulo, String autor, int paginas){
   this.titulo = titulo;
   this.autor = autor;
   this.paginas = paginas;
}

public void mostrarTipoLibro(){
    if(this.paginas==0){
        System.out.println("Información de extensión no disponible");
    }else if(this.paginas>0 && this.paginas<=100){
        System.out.println("Es un folleto");
    }else{
        System.out.println("Es un Libro Estandar");
    }
}

public static void main(String[] args) {
    Biblioteca libro = new Biblioteca("el viejo y el mar", "Eduar Guerrero");
    libro.mostrarTipoLibro();
    Biblioteca libro2 = new Biblioteca("el viejo y el mar", "Eduar Guerrero",101);
    libro2.mostrarTipoLibro();

}

}
