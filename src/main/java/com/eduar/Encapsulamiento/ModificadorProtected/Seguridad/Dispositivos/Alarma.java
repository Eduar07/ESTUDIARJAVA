package com.eduar.Encapsulamiento.ModificadorProtected.Seguridad.Dispositivos;

public class Alarma {

    public String zona;
    protected boolean senorActivado;

    public Alarma(String zona) {
        this.zona = zona;
        this.senorActivado = false;
    }

    public Alarma(String zona, boolean senorActivado) {
        this.zona = zona;
        this.senorActivado = senorActivado;
    }

    protected void dispararSirena() {
        if (senorActivado == true) {

            System.out.println("Alarma Activada");
            System.out.println("!ALERTA EN " + zona + "! BEEP BEEP BEEP!");

        } else {
            System.out.println("Alarma desactivada");
        }
    }
}
