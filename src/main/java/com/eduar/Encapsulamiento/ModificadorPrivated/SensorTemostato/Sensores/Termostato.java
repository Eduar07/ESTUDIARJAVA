package com.eduar.Encapsulamiento.ModificadorPrivated.SensorTemostato.Sensores;

public class Termostato {
    private double temperatura;

    public Termostato(double temperatura) {
      setTemperatura(temperatura);
    }

    
    public double getTemperatura(){
        return temperatura;
    }

    public void setTemperatura(double temp){
        
        if(temp>100){
            this.temperatura = 100.0;
            System.out.println("Aviso de seguridad la temperatura quedo ajustada a 100");
            
        }else if(temp<0){
            this.temperatura = 0.0;
           System.out.println("Se ajusto automaticamente la temperatura a 0 grados");
           
        }else{
            this.temperatura = temp;
            System.out.println("La temperatura esta en su monitorio normal " + getTemperatura() + " Grados ");
        }
    }
}
