package com.eduar.Encapsulamiento.ModificadorPublic.GameEngine.Prueba6;

import com.eduar.Encapsulamiento.ModificadorPublic.GameEngine.Prueba6.Jugador;
import com.eduar.Encapsulamiento.ModificadorPublic.GameEngine.Prueba6.Partida;
public class Partida {

    public void iniciarDuelo(Jugador ju1, Jugador ju2){
        if(ju1.nivel>ju2.nivel){
           System.out.println( "Ganador: " + ju1.nickame + " por ventaja de nivel ");
        }else if(ju2.nivel>ju1.nivel){
            System.out.println("Ganador: " + ju2.nickame + " por ventaja de nivel ");
        }else{
            System.out.println("Empate Técnico: Ambos tienen el mismo nivel.");
        }
    }
}
