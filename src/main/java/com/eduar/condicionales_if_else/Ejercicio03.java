package com.eduar.condicionales_if_else;
/*Sistema de Calificaciones (Múltiples condiciones):

Crea Ejercicio03.java.

Pide una nota del 1 al 10.

Lógica:

9 a 10: "Sobresaliente".

7 a 8: "Notable".

5 a 6: "Aprobado".

0 a 4: "Reprobado".

Cualquier otro número: "Nota no válida". */
import javax.swing.JOptionPane;


public class Ejercicio03 {

  public static void main(String[] args) {
    int nota;

    String nota1 = JOptionPane.showInputDialog(null, "Ingrese la nota");
    nota = Integer.parseInt(nota1);
   if((nota>=9 && nota<=10)){
     System.out.println("La nota es sobresaliente");
   }else if((nota>=7 && nota<=8)){
         System.out.println("La nota es Notable");
   }else if((nota>=6 && nota<=5)){
         System.out.println("La nota es Aprobado");
   }else if(nota>=0 && nota<=4){
         System.out.println("La nota es Reprobado");
   }else{
    System.out.println("la opcion es invalida");
   }
    }
    
}

