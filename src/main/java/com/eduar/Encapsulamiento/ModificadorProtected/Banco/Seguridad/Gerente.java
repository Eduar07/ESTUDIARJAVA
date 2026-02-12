package com.eduar.Encapsulamiento.ModificadorProtected.Banco.Seguridad;

public class Gerente {

    public String admin = "Admin123";

    public void intentarAcceeso(Boveda b, String clave) {
        if (admin == clave) {
            b.abrirPuertaAcero();
        } else {
            System.out.println("ACCESO DENEGADO: El Gerente no pudo validar la identidad");
        }
    }

}
