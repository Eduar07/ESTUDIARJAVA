package com.eduar.POO;

public class Estudiante {


    String nombre = "Eduar Humberto Guerrero Vergel";
    int nota;

    public void resultado(int nota1){
        if((nota1>=9 && nota1<=10)){
            System.out.println("Sobresaliente");
        }else if((nota1>=7 && nota1 <=8)){
            System.out.println("Aprobado");
        }else if(nota1>=5 && nota1 <=6){
            System.out.println("Reprobado");
        }else if(nota1>=0 && nota1 <=4){
            System.out.println("Notable");
        }else{
            System.out.println("Nota no valida");
        }
    }

    public void mostrarInfo(){
        System.out.println("Nombre: " + nombre + ": Tu nota es");
    }

    public static void main(String[] args) {
        Estudiante estudiante1 = new Estudiante();
        estudiante1.mostrarInfo();
        estudiante1.resultado(1);
    }

}
