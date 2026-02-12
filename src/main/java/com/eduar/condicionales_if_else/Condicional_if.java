package com.eduar.condicionales_if_else;

import javax.swing.JOptionPane;

public class Condicional_if {
        

    public static void main(String[] args) {
        String nombre;
        int edad;


    nombre = JOptionPane.showInputDialog(null, "Ingrese su nombre:");
    String edad2= JOptionPane.showInputDialog(null, "Ingresa tu edad...");
    edad = Integer.parseInt(edad2);

    if(edad<12){
        JOptionPane.showMessageDialog(null, "eres un niño");
    }else if(edad>12 && edad<19){
        JOptionPane.showMessageDialog(null, "Eres un adolecente");
    }else{
        JOptionPane.showMessageDialog(null, "Eres un adulto");

    }
    }

}
