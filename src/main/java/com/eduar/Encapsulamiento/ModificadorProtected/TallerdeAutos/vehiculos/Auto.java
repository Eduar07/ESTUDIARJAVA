package com.eduar.Encapsulamiento.ModificadorProtected.TallerdeAutos.vehiculos;

public class Auto {

    public String marca;
    protected boolean estadoMotor;

    public Auto(String marca) {
        this.marca = marca;
        this.estadoMotor = false;
    }

    public Auto(String marca, boolean estadoMotor) {
        this.marca = marca;
        this.estadoMotor = estadoMotor;
    }

    protected void encenderMotor() {
        if (estadoMotor == true) {
            System.out.println("Rugiendo....");
            System.out.println("El Motor del " + marca + " ahora esta Encendido");
            
            
            
            
            
            
            
            
        
        }
    }
}
