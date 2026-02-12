package com.eduar.Encapsulamiento.ModificadorPrivated.RedSocial.Perfiles;

public class Usuario {
    private String nickname;
    private int edad;

    public Usuario(String nickname, int edad) {
        this.nickname = nickname;
        setEdad(edad);

    }

    public String getNickame() {
        return nickname;
    }

    public int getEdad() {
        return edad;
    }
    
    public void setEdad(int cumple){
        if(cumple>=1 && cumple<=110){
           this.edad = cumple;
           
        }else{
            System.out.println("-- ERROR: La edad " + cumple + "es invalido se asignarà  0.0");
            this.edad = 0;
        }
    }
}
