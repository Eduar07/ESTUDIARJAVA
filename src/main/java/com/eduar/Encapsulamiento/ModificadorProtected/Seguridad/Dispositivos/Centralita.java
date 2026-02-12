package com.eduar.Encapsulamiento.ModificadorProtected.Seguridad.Dispositivos;

public class Centralita {

    public void monitorear(Alarma a) {
        System.out.println("Monitoreando la zona: " + a.zona);
        a.dispararSirena();
    }
}
