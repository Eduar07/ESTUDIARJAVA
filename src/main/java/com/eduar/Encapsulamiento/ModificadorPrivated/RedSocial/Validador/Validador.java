package com.eduar.Encapsulamiento.ModificadorPrivated.RedSocial.Validador;
import com.eduar.Encapsulamiento.ModificadorPrivated.RedSocial.Perfiles.Usuario;

public class Validador {
    
    public void verificarAcceso(Usuario u){
        
        if(u.getEdad()>= 18) {
            System.out.println("Acceso concedido a " + u.getNickame() + ": Contenido Premium");
            
        }else{
            System.out.println("Acceso Limitado para " +u.getNickame() + ": Modo Infantil");
        }
    }
}
