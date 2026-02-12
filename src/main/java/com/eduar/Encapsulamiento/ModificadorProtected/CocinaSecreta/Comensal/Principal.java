package com.eduar.Encapsulamiento.ModificadorProtected.CocinaSecreta.Comensal;

import com.eduar.Encapsulamiento.ModificadorProtected.CocinaSecreta.Cocina.Receta;
import com.eduar.Encapsulamiento.ModificadorProtected.CocinaSecreta.Cocina.Chef;

public class Principal {
public static void main(String[] args) {
    Receta receta = new Receta("arroz con atun");
    Chef plato = new Chef();
    plato.prepararPlato(receta);
    
}
}
