package com.eduar.SobrecargaDeMetodos;

public class Termostato {
double temperatura;

public Termostato(){
  this.temperatura = 20.0;
}

public Termostato(double nuevaTemp){
    this.temperatura = nuevaTemp;
}

public void ajustar(double nuevaTemp) {
    this.temperatura = nuevaTemp; // <--- ACTUALIZAMOS EL VALOR REAL DEL TERMOSTATO
    
    if (this.temperatura > 30) {
        System.out.println("Alerta: Muy caluroso. Nueva temp: " + this.temperatura);
    } else if (this.temperatura >= 10 && this.temperatura <= 30) {
        System.out.println("Nivel normal. Nueva temp: " + this.temperatura);
    } else {
        System.out.println("Alerta: Muy frío. Nueva temp: " + this.temperatura);
    }
}

public static void main(String[] args) {
    Termostato temp = new Termostato();
    temp.ajustar(45);

    Termostato temp2 = new Termostato(10);
    temp2.ajustar(1);
}

}
