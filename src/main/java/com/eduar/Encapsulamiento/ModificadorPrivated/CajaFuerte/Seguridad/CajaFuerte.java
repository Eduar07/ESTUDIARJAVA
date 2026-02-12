package com.eduar.Encapsulamiento.ModificadorPrivated.CajaFuerte.Seguridad;

public class CajaFuerte {
    private double dinero;
    private String clave;

    
    public CajaFuerte(double dinero, String clave){
       this.dinero = dinero;
       setClave(clave);
    }

    
    public double getDinero(){
        return dinero;
    }

    
    public void setClave(String pin){
        
        if(pin.length() < 4){
            this.clave = "0000";
            System.out.println("Error, el pin debe tener 4 o mas caracteres ");
            
        }else{
            this.clave = pin;
            System.out.println("Clave asignada correctamente");
        }
    }
}
