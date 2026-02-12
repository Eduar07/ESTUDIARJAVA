package com.eduar.ColaboracionClases.GestionEscolar;
/*Vamos al Ejercicio 5: El Gran Final (Gestión Escolar)
Este ejercicio es el "examen final" de este bloque. Vamos a mezclar Sobrecarga, Colaboración y Lógica de Aprobación.

1. Clase Estudiante
Atributos: nombre, nivel (ej: Primaria, Secundaria).

Constructor 1: Solo nombre (Nivel por defecto: "Bachillerato").

Constructor 2: nombre y nivel.

2. Clase Examen
Atributos: materia, nota (de 0.0 a 100.0).

Constructor: Recibe materia y nota.

Método public void mostrarResultado(Estudiante e):

Debe recibir al objeto Estudiante.

Lógica:

Si la nota es >= 60, imprimir: "Felicidades [nombre], aprobaste [materia] en el nivel [nivel]".

Si la nota es < 60, imprimir: "Lo siento [nombre], debes repetir el examen de [materia]".

3. Clase Principal
Pide el nombre del estudiante.

Pregunta si quieres ingresar el nivel manualmente (si/no).

Usa la lógica de declarar la variable Estudiante alumno; antes del if para elegir el constructor.

Pide materia y nota, crea el objeto Examen y haz que colaboren. */

import java.util.Scanner;

import com.eduar.Metodos_Parametros.Socio;

class Estudiante{
    String nombre;
    String nivel;


    public Estudiante(String nombre){
        this.nombre = nombre;
        this.nivel = "bachiderato";
    }

    public  Estudiante(String nombre, String nivel){
        this.nombre = nombre;
        this.nivel = nivel;
    }
}


class Examen{
    String materia;
    double nota;

    public Examen(String materia, double nota){
        this.materia = materia;
        this.nota = nota;
    }

    void mostrarResultado(Estudiante e){
    
        if(nota>=6.0){
            System.out.println("Felicidades " + e.nombre + " Aprobastes " + materia + " en el nivel "  + e.nivel);
        }else{
            System.out.println("Lo siento "  + e.nombre + " debes repetir el examen de " + materia);
        }

    }
}

public class Principal {

public static void main(String[] args) {
    
        Scanner lector = new Scanner(System.in);

        System.out.print("Ingrese el nombre del estudiante: ");
        String n = lector.nextLine();
        
        System.out.print("¿Conoce en que nivel esta? (si/no): ");
        String r = lector.nextLine();

        Estudiante alumno; 
        
        if (r.equalsIgnoreCase("si")) {
             System.out.print("Ingrese el nombre del nivel: ");
            String cat = lector.nextLine(); //
            alumno = new Estudiante(n, cat);
        } else {
            alumno = new Estudiante(n);
        }

        System.out.print("Ingrese el nombre de la materia: ");
        String m = lector.nextLine();
        System.out.print("¿indique la nota de la materia?: ");
        double not = lector.nextDouble();

        Examen ejercicio = new Examen(m, not);

        ejercicio.mostrarResultado(alumno);
    
        lector.close();
}

}
