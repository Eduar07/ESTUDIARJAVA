package com.eduar.Encapsulamiento.ModificadorPublic.GameEngine.Prueba6;

import com.eduar.Encapsulamiento.ModificadorPublic.GameEngine.Prueba6.Jugador;
import com.eduar.Encapsulamiento.ModificadorPublic.GameEngine.Prueba6.Partida;
public class Jugador {
  public String nickame;
  public int nivel;

  public Jugador(String nickame){
    this.nickame = nickame;
    this.nivel = 1;
  }

  public Jugador(String nickame, int nivel){
    this.nickame = nickame;
    this.nivel = nivel;
  }


}
