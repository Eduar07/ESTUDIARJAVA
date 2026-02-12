package com.eduar.Metodos_Parametros;

public class Socio {

    String nombre;
    int edad;
    String[] categorias = {"Socio vitalicio", "Socio activo"};

public Socio(String nombre, int edad){
    this.nombre = nombre;
    this.edad = edad;
}

public void ascender(int aniosAntiguedad){
if(aniosAntiguedad>10){
    System.out.println("Categoria: " + categorias[0]);
}else{
    System.out.println("Categoria: " + categorias[1]);
}
}

public void mostrarInfo(){
System.out.println("Nombre " + nombre);
System.out.println("Edad " + edad);

}

public static void main(String[] args) {
    Socio persona = new Socio("Eduar Guerrero", 35);
    persona.ascender(9);
    persona.mostrarInfo();
}


}
