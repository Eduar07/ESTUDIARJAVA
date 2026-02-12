package com.eduar.Encapsulamiento.ModificadorProtected.Gimnasio.main;

import com.eduar.Encapsulamiento.ModificadorProtected.Gimnasio.personal.Atleta;
import com.eduar.Encapsulamiento.ModificadorProtected.Gimnasio.personal.Entrenador;

public class Principal {
  public static void main(String[] args) {
    Atleta atleta = new Atleta("Eduar", 2);
    /*atleta.realizarEsfuerzo();*/
    Entrenador  entrenador = new Entrenador();
    entrenador.supervisar(atleta);
  }
}
